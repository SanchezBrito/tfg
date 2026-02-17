package com.example.proyecto_tfg_alex;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.proyecto_tfg_alex.databinding.FragmentAltahabilidadBinding;
import com.google.firebase.messaging.FirebaseMessaging;

public class altahabilidad extends Fragment {

    private FragmentAltahabilidadBinding binding;

    public altahabilidad() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Se infla el layout usando ViewBinding en lugar de findViewById
        binding = FragmentAltahabilidadBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Cargar categorias
        String[] categorias = {
                "Programación",
                "Web",
                "Redes",
                "Bases de Datos",
                "Ciberseguridad",
                "Android"
        };

        // Adapter necesario para que el Spinner pueda mostrar el array de categorias
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getContext(),
                android.R.layout.simple_spinner_dropdown_item,
                categorias
        );

        binding.spinnerCategoria.setAdapter(adapter);

        // Instancia del helper de SQLite para guardar la ficha
        DatabaseHelper dbHelper = new DatabaseHelper(getContext());

        // BOTON GUARDAR
        binding.btnGuardarFicha.setOnClickListener(v -> {

            // Validación mínima para evitar parsear un string vacío a int
            if(binding.inputEdad.getText().toString().isEmpty()){
                Toast.makeText(getContext(),
                        "Introduce edad",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int edad = Integer.parseInt(binding.inputEdad.getText().toString());
            String desc = binding.inputDescripcion.getText().toString().trim();
            String categoria = binding.spinnerCategoria.getSelectedItem().toString();

            // Se recibe el usuario desde el fragment anterior mediante argumentos de navegación
            final String usuario = getArguments() != null
                    ? getArguments().getString("usuario")
                    : "Anonimo";

            // Firebase genera un token único del dispositivo para poder enviar notificaciones push
            // La obtención es asíncrona, por eso se usa addOnCompleteListener
            FirebaseMessaging.getInstance().getToken()
                    .addOnCompleteListener(task -> {

                        if (!task.isSuccessful()) {
                            Toast.makeText(getContext(),"Token error",Toast.LENGTH_SHORT).show();
                            return;
                        }

                        String token = task.getResult();

                        // Se guarda en SQLite la ficha junto al token FCM
                        // Esto permite luego enviar notificaciones al usuario concreto
                        boolean ok = dbHelper.insertarFicha(
                                usuario,
                                edad,
                                desc,
                                categoria,
                                token
                        );

                        if(ok){
                            Toast.makeText(getContext(),
                                    "Ficha guardada",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getContext(),
                                    "Error guardando",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });

        // Navegación al tablón (primer fragment del nav graph)
        binding.btnIrTablon.setOnClickListener(v ->
                NavHostFragment.findNavController(altahabilidad.this)
                        .navigate(R.id.FirstFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Importante en fragments con ViewBinding para evitar memory leaks
        binding = null;
    }
}
