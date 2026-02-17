package com.example.proyecto_tfg_alex;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.proyecto_tfg_alex.databinding.FragmentSolicitudesBinding;

import java.util.ArrayList;

public class solicitudes extends Fragment {

    private FragmentSolicitudesBinding binding;
    private DatabaseHelper db;
    private String usuario;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflado mediante ViewBinding
        binding = FragmentSolicitudesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Usuario recibido desde el fragment anterior (sesión actual)
        usuario = getArguments() != null
                ? getArguments().getString("usuario")
                : null;

        db = new DatabaseHelper(getContext());

        // Primera carga de datos
        cargarSolicitudes();

        binding.btnVolver.setOnClickListener(v ->
                NavHostFragment.findNavController(solicitudes.this)
                        .navigateUp()
        );
    }

    // =====================================================
    // 🔥 METODO PARA RECARGAR TODO (TIEMPO REAL)
    // =====================================================
    private void cargarSolicitudes(){

        // ============================
        // RECIBIDAS
        // ============================
        ArrayList<Solicitud> listaRecibidas = new ArrayList<>();

        // Solo devuelve solicitudes pendientes donde el usuario es el ayudante
        Cursor c1 = db.obtenerSolicitudesRecibidas(usuario);

        while(c1.moveToNext()){
            listaRecibidas.add(new Solicitud(
                    c1.getInt(0),
                    c1.getString(1),
                    usuario,
                    c1.getString(2),
                    c1.getString(3)
            ));
        }
        c1.close();

        binding.recyclerRecibidas.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        // Se pasa un callback al adapter para que al aceptar/rechazar
        // vuelva a ejecutarse cargarSolicitudes() y refresque ambas listas
        binding.recyclerRecibidas.setAdapter(
                new SolicitudAdapter(listaRecibidas, db,
                        () -> cargarSolicitudes())
        );

        // ============================
        // ENVIADAS
        // ============================
        ArrayList<Solicitud> listaEnviadas = new ArrayList<>();

        // Consulta manual para obtener todas las enviadas (no solo pendientes)
        Cursor c2 = db.getReadableDatabase().rawQuery(
                "SELECT id, solicitante, ayudante, mensaje, estado FROM solicitudes WHERE solicitante=?",
                new String[]{usuario}
        );

        while(c2.moveToNext()){
            listaEnviadas.add(new Solicitud(
                    c2.getInt(0),
                    c2.getString(1),
                    c2.getString(2),
                    c2.getString(3),
                    c2.getString(4)
            ));
        }
        c2.close();

        binding.recyclerEnviadas.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        binding.recyclerEnviadas.setAdapter(
                new SolicitudEnviadaAdapter(listaEnviadas, getContext())
        );

        // ============================
        // MENSAJES VACIOS
        // ============================
        // Si no hay datos se muestra un texto informativo
        binding.txtSinRecibidas.setVisibility(
                listaRecibidas.isEmpty() ? View.VISIBLE : View.GONE
        );

        binding.txtSinEnviadas.setVisibility(
                listaEnviadas.isEmpty() ? View.VISIBLE : View.GONE
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Evita memory leaks en fragments con ViewBinding
        binding = null;
    }
}
