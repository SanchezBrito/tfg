package com.example.proyecto_tfg_alex;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.proyecto_tfg_alex.databinding.FragmentModoUsuarioBinding;

public class modoUsuario extends Fragment {

    private FragmentModoUsuarioBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentModoUsuarioBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ============================
        // Usuario logueado
        // ============================
        final String usuario = getArguments() != null
                ? getArguments().getString("usuario")
                : "Usuario";

        binding.txtBienvenida.setText("Bienvenido " + usuario);

        // ============================
        // DAR AYUDA
        // ============================
        binding.btnDarAyuda.setOnClickListener(v -> {

            Bundle bundle = new Bundle();
            bundle.putString("usuario", usuario);

            NavHostFragment.findNavController(modoUsuario.this)
                    .navigate(R.id.action_modoUsuario_to_altahabilidad, bundle);
        });

        // ============================
        // BUSCAR AYUDA
        // ============================
        binding.btnBuscarAyuda.setOnClickListener(v ->
                NavHostFragment.findNavController(modoUsuario.this)
                        .navigate(R.id.FirstFragment)
        );

        // ============================
        // 🔥 SOLICITUDES (NUEVO)
        // ============================
        binding.btnSolicitudes.setOnClickListener(v -> {

            Bundle bundle = new Bundle();
            bundle.putString("usuario", usuario);

            NavHostFragment.findNavController(modoUsuario.this)
                    .navigate(R.id.action_modoUsuario_to_solicitudes, bundle);
        });
        binding.btnCambiarUsuario.setOnClickListener(v ->
                NavHostFragment.findNavController(modoUsuario.this)
                        .navigate(R.id.login)
        );

        binding.btnIrMenuPrincipal.setOnClickListener(v ->
                NavHostFragment.findNavController(modoUsuario.this)
                        .navigate(R.id.FirstFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
