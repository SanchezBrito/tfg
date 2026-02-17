package com.example.proyecto_tfg_alex;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.content.ContentValues;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "tfg.db";
    // Cambiar este número obliga a Android a ejecutar onUpgrade y recrear la BD
    private static final int DB_VERSION = 5; // 🔥 subir versión

    public static final String TABLE_USERS = "usuarios";
    public static final String TABLE_FICHAS = "fichas";
    public static final String TABLE_SOLICITUDES = "solicitudes";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // ===============================
    // CREAR TABLAS
    // ===============================
    @Override
    public void onCreate(SQLiteDatabase db) {

        // Tabla de cuentas de la aplicación (login)
        db.execSQL(
                "CREATE TABLE usuarios(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT," +
                        "email TEXT," +
                        "password TEXT)"
        );

        // Ficha pública del usuario visible en el tablón
        // Incluye el token FCM necesario para poder enviarle notificaciones push
        db.execSQL(
                "CREATE TABLE fichas(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "usuario TEXT," +
                        "edad INTEGER," +
                        "descripcion TEXT," +
                        "categoria TEXT," +
                        "token TEXT)"
        );

        // Solicitudes de ayuda entre usuarios
        // estado: pendiente / aceptada / rechazada
        db.execSQL(
                "CREATE TABLE solicitudes(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "solicitante TEXT," +
                        "ayudante TEXT," +
                        "mensaje TEXT," +
                        "estado TEXT)"
        );
    }

    // ===============================
    // UPGRADE
    // ===============================
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Estrategia simple: borrar todo y recrear
        // En producción normalmente se migran datos, pero en un TFG simplifica pruebas
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS fichas");
        db.execSQL("DROP TABLE IF EXISTS solicitudes");
        onCreate(db);
    }

    // ===============================
    // USUARIOS
    // ===============================
    public boolean insertarUsuario(String nombre,String email,String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nombre", nombre);
        v.put("email", email);
        v.put("password", password);
        // insert devuelve -1 si falla
        return db.insert(TABLE_USERS,null,v) != -1;
    }

    public boolean loginUsuario(String nombre,String password){
        SQLiteDatabase db = this.getReadableDatabase();
        // Uso de parámetros ? para evitar SQL Injection
        Cursor c = db.rawQuery(
                "SELECT * FROM usuarios WHERE nombre=? AND password=?",
                new String[]{nombre,password});
        boolean ok = c.getCount()>0;
        c.close();
        return ok;
    }

    // ===============================
    // FICHAS
    // ===============================
    public boolean insertarFicha(String usuario,int edad,
                                 String descripcion,String categoria,String token){

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("usuario",usuario);
        v.put("edad",edad);
        v.put("descripcion",descripcion);
        v.put("categoria",categoria);
        v.put("token",token);

        return db.insert(TABLE_FICHAS,null,v) != -1;
    }

    public Cursor obtenerFichasPorCategoria(String categoria){
        SQLiteDatabase db = this.getReadableDatabase();
        // Solo devuelve lo necesario para listar usuarios en el tablón
        return db.rawQuery(
                "SELECT usuario, descripcion FROM fichas WHERE categoria=?",
                new String[]{categoria});
    }

    public Cursor obtenerFichaCompleta(String usuario){
        SQLiteDatabase db = this.getReadableDatabase();
        // Datos completos de perfil, incluido token para notificaciones
        return db.rawQuery(
                "SELECT usuario, edad, descripcion, categoria, token FROM fichas WHERE usuario=?",
                new String[]{usuario});
    }

    public String obtenerTokenUsuario(String usuario){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT token FROM fichas WHERE usuario=?",
                new String[]{usuario});

        // moveToFirst comprueba si existe al menos un resultado
        if(c.moveToFirst()){
            String t=c.getString(0);
            c.close();
            return t;
        }
        c.close();
        return null;
    }

    // ===============================
    // SOLICITUDES
    // ===============================
    public boolean insertarSolicitud(String solicitante,String ayudante,String mensaje){

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("solicitante",solicitante);
        v.put("ayudante",ayudante);
        v.put("mensaje",mensaje);
        // Estado inicial siempre pendiente hasta que el ayudante responda
        v.put("estado","pendiente");

        return db.insert(TABLE_SOLICITUDES,null,v) != -1;
    }

    // ⭐ SOLO PENDIENTES (IMPORTANTE)
    public Cursor obtenerSolicitudesRecibidas(String usuario){
        SQLiteDatabase db = this.getReadableDatabase();
        // Solo se muestran las pendientes porque las aceptadas/rechazadas ya fueron gestionadas
        return db.rawQuery(
                "SELECT id, solicitante, mensaje, estado FROM solicitudes " +
                        "WHERE ayudante=? AND estado='pendiente'",
                new String[]{usuario});
    }

    // ⭐ ENVIADAS
    public Cursor obtenerSolicitudesEnviadas(String usuario){
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT id, ayudante, mensaje, estado FROM solicitudes " +
                        "WHERE solicitante=?",
                new String[]{usuario});
    }

    // ⭐ CAMBIAR ESTADO
    public void actualizarEstadoSolicitud(int id,String estado){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("estado",estado);
        // update modifica la fila concreta usando su id
        db.update(TABLE_SOLICITUDES,v,"id=?",new String[]{String.valueOf(id)});
    }

    public String obtenerEmailUsuario(String nombre){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT email FROM usuarios WHERE nombre=?",
                new String[]{nombre});

        if(c.moveToFirst()){
            String email = c.getString(0);
            c.close();
            return email;
        }

        c.close();
        return "";
    }


}
