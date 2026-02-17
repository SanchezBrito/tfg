package com.example.proyecto_tfg_alex;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.proyecto_tfg_alex.databinding.FragmentRegistroBinding;

public class registro extends Fragment {

    private FragmentRegistroBinding binding;

    public registro() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // 🔥 Inicializar binding (MUY IMPORTANTE)
        binding = FragmentRegistroBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        DatabaseHelper dbHelper = new DatabaseHelper(getContext());

        binding.btnCrearCuenta.setOnClickListener(v -> {

            String nombre = binding.inputNombre.getText().toString();
            String email = binding.inputEmail.getText().toString();
            String pass = binding.inputPassword.getText().toString();

            if(dbHelper.insertarUsuario(nombre,email,pass)){

                Toast.makeText(getContext(),
                        "Usuario registrado correctamente",
                        Toast.LENGTH_SHORT).show();

                NavHostFragment.findNavController(registro.this)
                        .navigateUp();

            } else {

                Toast.makeText(getContext(),
                        "Error al registrar",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
