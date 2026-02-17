package com.example.proyecto_tfg_alex;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.ViewHolder> {

    // Lista de datos que se mostrarán en el RecyclerView
    private ArrayList<Categoria> lista;

    // Referencia al fragment actual para poder usar el NavController al navegar
    private Fragment fragment;

    public CategoriaAdapter(ArrayList<Categoria> lista, Fragment fragment) {
        this.lista = lista;
        this.fragment = fragment;
    }

    // ViewHolder representa una fila (card) del RecyclerView
    // Guarda las referencias a las vistas para evitar buscarlas cada vez (mejora rendimiento)
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagen;
        TextView texto;

        public ViewHolder(View v) {
            super(v);
            imagen = v.findViewById(R.id.imgCategoria);
            texto = v.findViewById(R.id.txtNombreCategoria);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        // Se infla el layout XML de cada elemento de la lista
        // Solo se crea cuando el RecyclerView necesita nuevas celdas
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_item_categoria, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        // Obtiene el objeto de datos correspondiente a esa posición
        Categoria categoria = lista.get(position);

        // Asigna los datos a la vista
        holder.texto.setText(categoria.getNombre());
        holder.imagen.setImageResource(categoria.getImagen());

        // Click sobre la tarjeta completa
        // Navega al fragment de lista de usuarios pasando la categoría seleccionada
        holder.itemView.setOnClickListener(v -> {

            Bundle bundle = new Bundle();
            bundle.putString("categoria", categoria.getNombre());

            NavHostFragment.findNavController(fragment)
                    .navigate(R.id.action_FirstFragment_to_listaUsuarios, bundle);
        });
    }

    @Override
    public int getItemCount() {
        // Número total de elementos que tendrá el RecyclerView
        return lista.size();
    }
}
