package com.example.proyecto_tfg_alex;

import android.util.Log;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFireBaseService extends FirebaseMessagingService {

    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);

        Log.d("TOKEN_FIREBASE", token);

        // Aquí luego lo guardaremos en SQLite o Firebase
    }

    @Override
    public void onMessageReceived(RemoteMessage message) {
        super.onMessageReceived(message);

        Log.d("MENSAJE", "Mensaje recibido");
    }
}
