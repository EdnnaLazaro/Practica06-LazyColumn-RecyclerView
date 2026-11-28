# Práctica 06 – LazyColumn y RecyclerView

Aplicación Android que muestra una lista de contactos con nombre y teléfono. Permite alternar entre LazyColumn y RecyclerView y muestra un mensaje Toast al seleccionar un contacto.

## Estructura del código

- `MainActivity.kt`: inicia la aplicación y aplica el tema visual.
- `Contacto.kt`: define el modelo y la lista de contactos de ejemplo.
- `ListaScreen.kt`: muestra los contactos y permite alternar entre ambas listas.
- `ContactoAdapter.kt`: vincula los contactos con RecyclerView y detecta cambios mediante DiffUtil.
- `item_contacto.xml`: define el diseño de las tarjetas de RecyclerView.

## Tecnologías utilizadas

Kotlin, Jetpack Compose, Material Design 3 y RecyclerView.

## Ejecución

Abrir el proyecto en Android Studio, sincronizar Gradle y ejecutar la aplicación en un emulador o dispositivo Android. El proyecto original no incluye Gradle Wrapper.
