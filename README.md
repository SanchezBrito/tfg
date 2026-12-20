# TFG: app de ayuda entre estudiantes

App Android que hice como proyecto de fin de ciclo del Grado Superior en DAM (2026). Sirve para que los estudiantes se ayuden entre ellos: quien sabe de un tema ofrece su ayuda y quien la necesita se la pide.

## Qué hace

- Registro e inicio de sesión.
- Tablón con categorías: Programación, Web, Redes, Bases de Datos, Ciberseguridad y Android.
- **Dar ayuda:** creas tu ficha con una descripción y la categoría en la que puedes ayudar.
- **Buscar ayuda:** ves las fichas de cada categoría y envías una solicitud con un mensaje.
- **Solicitudes:** aceptas o rechazas las que te llegan y ves el estado de las que has enviado.
- Cuando te aceptan, puedes escribir al ayudante por email o crear un evento en el calendario del móvil.

## Con qué está hecha

Java · Android Studio · SQLite · Navigation Component · ViewBinding · RecyclerView · Firebase Cloud Messaging

## Estado

Es un prototipo de clase:

- Los datos se guardan en el propio móvil (SQLite), así que todavía no se comparten entre dispositivos.
- Las notificaciones push están empezadas pero no terminadas.

Los siguientes pasos serían una base de datos en la nube, guardar las contraseñas cifradas y terminar las notificaciones.

## Abrirla

Abre la carpeta `Proyecto_TFG_Alex` con Android Studio y ejecútala en un emulador o en un móvil Android.
