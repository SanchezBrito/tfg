package com.example.proyecto_tfg_alex;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_tfg_alex.databinding.FragmentItemSolicitudBinding;

import java.util.ArrayList;

public class SolicitudAdapter
        extends RecyclerView.Adapter<SolicitudAdapter.VH>{

    // Lista de solicitudes pendientes que se muestran en pantalla
    ArrayList<Solicitud> lista;

    // Acceso a la base de datos para poder cambiar el estado
    DatabaseHelper db;

    // Callback hacia el Fragment para poder recargar datos tras aceptar/rechazar
    OnSolicitudActualizada listener;

    // 🔥 INTERFAZ PARA REFRESCAR
    public interface OnSolicitudActualizada{
        void onActualizada();
    }

    // 🔥 NUEVO CONSTRUCTOR
    public SolicitudAdapter(ArrayList<Solicitud> lista,
                            DatabaseHelper db,
                            OnSolicitudActualizada listener){
        this.lista = lista;
        this.db = db;
        this.listener = listener;
    }

    class VH extends RecyclerView.ViewHolder{

        FragmentItemSolicitudBinding b;

        VH(FragmentItemSolicitudBinding binding){
            super(binding.getRoot());
            b = binding;
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent,int viewType){

        // Se infla el layout de cada solicitud usando ViewBinding
        FragmentItemSolicitudBinding binding =
                FragmentItemSolicitudBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                );

        return new VH(binding);
    }

    @Override
    public void onBindViewHolder(VH holder,int position){

        Solicitud s = lista.get(position);

        // Se rellenan los datos de la tarjeta
        holder.b.txtSolicitante.setText(s.solicitante);
        holder.b.txtMensaje.setText(s.mensaje);

        holder.b.btnAceptar.setOnClickListener(v -> {

            int pos = holder.getAdapterPosition();

            // Se comprueba que el elemento siga existiendo (evita errores por reciclado de vistas)
            if(pos != RecyclerView.NO_POSITION){

                // Cambia el estado en la base de datos
                db.actualizarEstadoSolicitud(s.id,"aceptada");

                // Se elimina de la lista local para que desaparezca visualmente
                lista.remove(pos);
                notifyItemRemoved(pos);

                // Notifica al Fragment para que vuelva a consultar datos si lo necesita
                if(listener != null){
                    listener.onActualizada();  // 🔥 RECARGA
                }
            }
        });

        holder.b.btnDenegar.setOnClickListener(v -> {

            int pos = holder.getAdapterPosition();

            if(pos != RecyclerView.NO_POSITION){

                // Cambia estado a rechazada
                db.actualizarEstadoSolicitud(s.id,"rechazada");

                lista.remove(pos);
                notifyItemRemoved(pos);

                if(listener != null){
                    listener.onActualizada();  // 🔥 RECARGA
                }
            }
        });
    }

    @Override
    public int getItemCount(){
        return lista.size();
    }
}
