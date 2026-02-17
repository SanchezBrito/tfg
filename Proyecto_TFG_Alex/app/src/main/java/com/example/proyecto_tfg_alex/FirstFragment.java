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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_tfg_alex.databinding.FragmentFirstBinding;

import java.util.ArrayList;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnRegistro.setOnClickListener(v ->
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_registro)
        );
        binding.btnLogin.setOnClickListener(v ->
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_login)
        );

        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("SESION", 0);

        String usuario = prefs.getString("usuario", null);

        if(usuario == null){
            binding.btnLogout.setVisibility(View.GONE);
        }else{
            binding.btnLogin.setVisibility(View.GONE);
            binding.btnRegistro.setVisibility(View.GONE);
        }



        binding.btnLogout.setOnClickListener(v -> {

            SharedPreferences prefs2 = requireActivity()
                    .getSharedPreferences("SESION", 0);

            prefs2.edit().clear().apply();

            Toast.makeText(getContext(),
                    "Sesión cerrada",
                    Toast.LENGTH_SHORT).show();

            // opcional: recargar fragment
            NavHostFragment.findNavController(FirstFragment.this)
                    .navigate(R.id.FirstFragment);
        });


        // RecyclerView referencia
        RecyclerView recycler = view.findViewById(R.id.recyclerCategorias);

        // Lista de categorias
        ArrayList<Categoria> lista = new ArrayList<>();
        lista.add(new Categoria("Programación", R.drawable.programacion));
        lista.add(new Categoria("Web", R.drawable.web));
        lista.add(new Categoria("Redes", R.drawable.redes));
        lista.add(new Categoria("Bases de Datos", R.drawable.basedatos));
        lista.add(new Categoria("Ciberseguridad", R.drawable.ciberseguridad));
        lista.add(new Categoria("Android", R.drawable.androiddev));

        // Adapter
        CategoriaAdapter adapter = new CategoriaAdapter(lista, this);

        // Layout en grid (2 columnas)
        recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recycler.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
