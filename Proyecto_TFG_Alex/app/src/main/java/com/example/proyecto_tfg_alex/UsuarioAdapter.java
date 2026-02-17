package com.example.proyecto_tfg_alex;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.ViewHolder>{

    // Lista de usuarios obtenidos de la BD que pertenecen a una categoría
    ArrayList<Usuario> lista;

    // Fragment necesario para poder usar la navegación
    Fragment fragment;

    public UsuarioAdapter(ArrayList<Usuario> lista, Fragment fragment){
        this.lista = lista;
        this.fragment = fragment;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView nombre, desc;
        ImageView avatar;

        public ViewHolder(View v){
            super(v);
            nombre = v.findViewById(R.id.nombreUsuario);
            desc = v.findViewById(R.id.descUsuario);
            avatar = v.findViewById(R.id.avatarUsuario);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        // Se infla la card de usuario
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_usuario_card,parent,false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder,int position){

        Usuario u = lista.get(position);

        holder.nombre.setText(u.getNombre());
        holder.desc.setText(u.getDescripcion());

        // Selección de avatar según la categoría de la ficha
        // Sirve como representación visual rápida del tipo de skill
        switch(u.getCategoria()){

            case "Programación":
                holder.avatar.setImageResource(R.drawable.avatar_programacion);
                break;

            case "Web":
                holder.avatar.setImageResource(R.drawable.avatar_web);
                break;

            case "Redes":
                holder.avatar.setImageResource(R.drawable.avatar_redes);
                break;

            case "Bases de Datos":
                holder.avatar.setImageResource(R.drawable.avatar_basedatos);
                break;

            case "Ciberseguridad":
                holder.avatar.setImageResource(R.drawable.avatar_ciberseguridad);
                break;

            case "Android":
                holder.avatar.setImageResource(R.drawable.avatar_android);
                break;

            default:
                // Icono por defecto si no coincide ninguna categoría
                holder.avatar.setImageResource(android.R.drawable.sym_def_app_icon);
        }

        holder.itemView.setOnClickListener(v->{

            Bundle bundle = new Bundle();
            // Se envía el nombre del usuario para cargar su ficha completa
            bundle.putString("usuarioFicha", u.getNombre());

            NavHostFragment.findNavController(fragment)
                    .navigate(R.id.action_listaUsuarios_to_verFicha,bundle);
        });
    }

    @Override
    public int getItemCount(){
        return lista.size();
    }
}
