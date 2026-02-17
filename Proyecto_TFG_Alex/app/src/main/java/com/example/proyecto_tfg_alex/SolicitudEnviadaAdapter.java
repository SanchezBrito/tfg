package com.example.proyecto_tfg_alex;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.CalendarContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_tfg_alex.databinding.FragmentItemSolicitudEnviadaBinding;

import java.util.ArrayList;
import java.util.Calendar;

public class SolicitudEnviadaAdapter
        extends RecyclerView.Adapter<SolicitudEnviadaAdapter.ViewHolder>{

    // Lista de solicitudes enviadas por el usuario
    ArrayList<Solicitud> lista;

    // Context necesario para lanzar intents (email, calendario, dialogs)
    Context context;

    // Acceso a la base de datos para obtener el email del ayudante
    DatabaseHelper db;

    public SolicitudEnviadaAdapter(ArrayList<Solicitud> lista, Context context){
        this.lista = lista;
        this.context = context;
        this.db = new DatabaseHelper(context);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        FragmentItemSolicitudEnviadaBinding b;

        public ViewHolder(FragmentItemSolicitudEnviadaBinding binding){
            super(binding.getRoot());
            b = binding;
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        // Se infla la tarjeta de solicitud enviada mediante ViewBinding
        FragmentItemSolicitudEnviadaBinding binding =
                FragmentItemSolicitudEnviadaBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false);

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder,int position){

        Solicitud s = lista.get(position);

        holder.b.txtDestino.setText("Para: " + s.ayudante);
        holder.b.txtMensaje.setText(s.mensaje);
        holder.b.txtEstado.setText("Estado: " + s.estado);

        // Cambia el color del estado según su valor
        switch(s.estado.toLowerCase()){

            case "aceptada":
                holder.b.txtEstado.setTextColor(0xFF4CAF50);
                break;

            case "rechazada":
                holder.b.txtEstado.setTextColor(0xFFF44336);
                break;

            default:
                // pendiente
                holder.b.txtEstado.setTextColor(0xFFFFC107);
        }

        // =================================================
        // BOTÓN CONTACTAR SOLO SI ACEPTADA
        // =================================================
        if(s.estado.equalsIgnoreCase("aceptada")){

            holder.b.btnContactar.setVisibility(View.VISIBLE);

            holder.b.btnContactar.setOnClickListener(v -> {

                Calendar calendario = Calendar.getInstance();

                // Primero se pide fecha
                DatePickerDialog datePicker = new DatePickerDialog(
                        context,
                        (view, year, month, day) -> {

                            // Después hora (flujo encadenado de dialogs)
                            TimePickerDialog timePicker = new TimePickerDialog(
                                    context,
                                    (view2, hour, minute) -> {

                                        String fecha =
                                                day + "/" + (month+1) + "/" + year +
                                                        " a las " + hour + ":" + minute;

                                        // Obtiene el email del ayudante desde SQLite
                                        String email =
                                                db.obtenerEmailUsuario(s.ayudante);

                                        // Intent implícito para abrir app de correo
                                        Intent intent = new Intent(Intent.ACTION_SENDTO);
                                        intent.setData(Uri.parse("mailto:" + email));
                                        intent.putExtra(Intent.EXTRA_SUBJECT,
                                                "Quedada SkillSwap");

                                        intent.putExtra(Intent.EXTRA_TEXT,
                                                "Hola!\n\nQuedamos el:\n" +
                                                        fecha +
                                                        "\n\nUn saludo");

                                        try{
                                            context.startActivity(intent);
                                        }catch(Exception e){
                                            e.printStackTrace();
                                        }

                                    },
                                    calendario.get(Calendar.HOUR_OF_DAY),
                                    calendario.get(Calendar.MINUTE),
                                    true
                            );

                            timePicker.show();

                        },
                        calendario.get(Calendar.YEAR),
                        calendario.get(Calendar.MONTH),
                        calendario.get(Calendar.DAY_OF_MONTH)
                );

                datePicker.show();
            });


            // ========= CALENDARIO (long click) =========
            // Mantener pulsado crea un evento directamente en el calendario del dispositivo
            holder.b.btnContactar.setOnLongClickListener(v -> {

                Calendar cal = Calendar.getInstance();

                Intent intent = new Intent(Intent.ACTION_INSERT);
                intent.setData(CalendarContract.Events.CONTENT_URI);
                intent.putExtra(CalendarContract.Events.TITLE,
                        "Quedada SkillSwap");
                intent.putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME,
                        cal.getTimeInMillis());

                context.startActivity(intent);
                return true;
            });

        }else{
            // Si no está aceptada no se permite contactar
            holder.b.btnContactar.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount(){
        return lista.size();
    }
}
