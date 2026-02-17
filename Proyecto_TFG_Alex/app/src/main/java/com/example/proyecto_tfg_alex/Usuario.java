package com.example.proyecto_tfg_alex;

public class Usuario {

    String nombre;
    String descripcion;
    String categoria;

    public Usuario(String n, String d, String c){
        nombre = n;
        descripcion = d;
        categoria = c;
    }

    public String getNombre(){ return nombre; }
    public String getDescripcion(){ return descripcion; }
    public String getCategoria(){ return categoria; }
}
