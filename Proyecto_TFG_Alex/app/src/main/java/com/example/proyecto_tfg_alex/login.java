package com.example.proyecto_tfg_alex;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.proyecto_tfg_alex.databinding.FragmentLoginBinding;

public class login extends Fragment {

    private FragmentLoginBinding binding;

    public login() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        DatabaseHelper dbHelper = new DatabaseHelper(getContext());

        binding.btnLoginEntrar.setOnClickListener(v -> {

            String nombre = binding.loginNombre.getText().toString();
            String pass = binding.loginPassword.getText().toString();

            if(dbHelper.loginUsuario(nombre, pass)){

                // 🔥 GUARDAR SESION
                SharedPreferences prefs = requireActivity()
                        .getSharedPreferences("SESION", 0);

                prefs.edit()
                        .putString("usuario", nombre)
                        .apply();

                Toast.makeText(getContext(),
                        "Login correcto",
                        Toast.LENGTH_SHORT).show();

                Bundle bundle = new Bundle();
                bundle.putString("usuario", nombre);

                NavHostFragment.findNavController(login.this)
                        .navigate(R.id.action_login_to_modoUsuario, bundle);

            } else {

                Toast.makeText(getContext(),
                        "Usuario o contraseña incorrectos",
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
