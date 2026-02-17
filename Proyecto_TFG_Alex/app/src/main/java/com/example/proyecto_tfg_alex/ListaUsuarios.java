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

import com.example.proyecto_tfg_alex.databinding.FragmentListaUsuariosBinding;

import java.util.ArrayList;

public class ListaUsuarios extends Fragment {

    private FragmentListaUsuariosBinding binding;

    public ListaUsuarios() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentListaUsuariosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String categoria = getArguments() != null
                ? getArguments().getString("categoria")
                : "";

        binding.tituloCategoria.setText("Usuarios en " + categoria);

        DatabaseHelper db = new DatabaseHelper(getContext());
        Cursor cursor = db.obtenerFichasPorCategoria(categoria);

        ArrayList<Usuario> lista = new ArrayList<>();

        while(cursor.moveToNext()){
            lista.add(new Usuario(
                    cursor.getString(0),
                    cursor.getString(1),
                    categoria
            ));
        }


        cursor.close();

        // RecyclerView setup
        UsuarioAdapter adapter = new UsuarioAdapter(lista, this);

        binding.recyclerUsuarios.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        binding.recyclerUsuarios.setAdapter(adapter);

        // Botón volver
        binding.btnVolverMenu.setOnClickListener(v ->
                NavHostFragment.findNavController(ListaUsuarios.this)
                        .navigate(R.id.FirstFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
