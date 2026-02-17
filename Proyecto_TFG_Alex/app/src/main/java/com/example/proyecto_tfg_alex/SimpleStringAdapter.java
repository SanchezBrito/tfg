package com.example.proyecto_tfg_alex;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SimpleStringAdapter extends RecyclerView.Adapter<SimpleStringAdapter.VH>{

    // Lista de textos simples que se mostrarán en el RecyclerView
    ArrayList<String> lista;

    public SimpleStringAdapter(ArrayList<String> lista){
        this.lista = lista;
    }

    // ViewHolder para una fila muy básica (solo un TextView)
    class VH extends RecyclerView.ViewHolder{
        TextView txt;
        VH(View v){
            super(v);
            // android.R.id.text1 pertenece al layout estándar simple_list_item_1
            txt = v.findViewById(android.R.id.text1);
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent,int viewType){
        // Se usa un layout nativo de Android en vez de uno personalizado
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_1,parent,false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH holder,int position){
        // Asigna el texto correspondiente a la posición
        holder.txt.setText(lista.get(position));
        // Color blanco manual en formato ARGB hexadecimal
        holder.txt.setTextColor(0xFFFFFFFF);
    }

    @Override
    public int getItemCount(){
        // Número de elementos totales
        return lista.size();
    }
}
