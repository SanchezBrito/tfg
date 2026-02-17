package com.example.proyecto_tfg_alex;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.proyecto_tfg_alex.databinding.FragmentVerFichaBinding;

public class VerFicha extends Fragment {

    private FragmentVerFichaBinding binding;

    private String usuarioFicha;   // Persona que ofrece ayuda
    private String usuarioActual;  // Usuario logueado

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentVerFichaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ==========================
        // Obtener usuario ficha
        // ==========================
        String info = getArguments() != null
                ? getArguments().getString("usuarioFicha")
                : null;

        if(info == null){
            Toast.makeText(getContext(),"Error cargando ficha",Toast.LENGTH_SHORT).show();
            NavHostFragment.findNavController(this).navigateUp();
            return;
        }

        usuarioFicha = info.split(" — ")[0];

        // ==========================
        // Obtener usuario logueado
        // ==========================
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("SESION", 0);

        usuarioActual = prefs.getString("usuario", null);

        // Si no hay sesión → bloquear solicitud
        if(usuarioActual == null){
            binding.btnSolicitarAyuda.setEnabled(false);
            Toast.makeText(getContext(),
                    "Debes iniciar sesión para solicitar ayuda",
                    Toast.LENGTH_LONG).show();
        }

        // No permitir solicitarte a ti mismo
        if(usuarioActual != null && usuarioActual.equals(usuarioFicha)){
            binding.btnSolicitarAyuda.setEnabled(false);
            binding.btnSolicitarAyuda.setText("Es tu perfil");
        }

        // ==========================
        // Mostrar ficha
        // ==========================
        DatabaseHelper db = new DatabaseHelper(getContext());
        Cursor cursor = db.obtenerFichaCompleta(usuarioFicha);

        if(cursor.moveToFirst()){
            binding.txtNombreUsuario.setText(cursor.getString(0));

            binding.txtDescripcionFicha.setText(
                    "Edad: " + cursor.getInt(1) +
                            "\nCategoria: " + cursor.getString(3) +
                            "\n\n" + cursor.getString(2)
            );
        }

        cursor.close();

        // ==========================
        // Botón solicitar ayuda
        // ==========================
        binding.btnSolicitarAyuda.setOnClickListener(v -> mostrarDialogoSolicitud());

        // ==========================
        // 🔥 BOTÓN VOLVER AL MENÚ
        // ==========================
        binding.btnVolverMenu.setOnClickListener(v ->
                NavHostFragment.findNavController(VerFicha.this)
                        .navigate(R.id.FirstFragment)
        );
    }

    // ====================================
    // DIALOGO SOLICITUD
    // ====================================
    private void mostrarDialogoSolicitud(){

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Enviar solicitud");

        final EditText input = new EditText(getContext());
        input.setHint("Escribe tu mensaje...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setPadding(40,20,40,20);

        builder.setView(input);

        builder.setPositiveButton("Enviar", (dialog, which) -> {

            String mensaje = input.getText().toString();

            DatabaseHelper db = new DatabaseHelper(getContext());

            boolean ok = db.insertarSolicitud(
                    usuarioActual,
                    usuarioFicha,
                    mensaje
            );

            if(ok){
                Toast.makeText(getContext(),
                        "Solicitud enviada ✔",
                        Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(getContext(),
                        "Error enviando solicitud",
                        Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
