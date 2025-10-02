# Servidor de Turnos

Este proyecto es una aplicación de escritorio en Java que funciona como un servidor para un sistema de gestión de turnos. Su propósito es mostrar en una pantalla (monitor) los últimos turnos llamados y permanecer a la escucha de peticiones de red para actualizar la vista y notificar con un sonido.

---

## Arquitectura

La aplicación sigue una arquitectura en capas, basada en el patrón **Modelo-Vista-Controlador (MVC)**:

*   **Vista (`paquete vista`):**
    *   Implementada con **Java Swing** para la interfaz gráfica (`Monitor.java`).
    *   Utiliza **Java Sockets** (`Servidor.java`) para escuchar peticiones de red de los clientes (puestos que llaman a un turno).
    *   Al recibir una petición, reproduce un sonido de notificación y actualiza la pantalla.

*   **Controlador (`paquete controlador`):**
    *   Contiene la lógica de negocio para la gestión de los turnos (`GestionTurnos.java`).
    *   Actúa como intermediario entre la Vista y el Modelo.

*   **Modelo (`paquete modelo`):**
    *   Gestiona el acceso a los datos utilizando el patrón **DAO (Data Access Object)**.
    *   Las clases DAO (`ServiciosDAO`, `MesasDAO`, etc.) se comunican con una base de datos **MySQL** a través de **JDBC**.
    *   Utiliza objetos **VO/DTO** para transferir datos entre las capas.

## Tecnologías Utilizadas

*   **Lenguaje:** Java
*   **Interfaz Gráfica:** Java Swing
*   **Comunicación en Red:** Java Sockets
*   **Base de Datos:** MySQL
*   **Sistema de Compilación:** Apache Ant
*   **Dependencias:**
    *   MySQL Connector/J (Driver JDBC)
    *   JLayer (para reproducción de audio MP3)

---

## Configuración del Entorno

### Prerrequisitos

1.  **JDK (Java Development Kit):** Asegúrate de tener instalado un JDK (versión 8 o superior).
2.  **Apache Ant:** Necesitas tener Ant instalado y configurado en el `PATH` de tu sistema.
3.  **Base de Datos MySQL:** Se requiere una base de datos MySQL en funcionamiento.

### Base de Datos

La aplicación necesita conectarse a una base de datos MySQL. Debes crear la base de datos y las tablas requeridas por la aplicación. Las tablas principales son:

*   `SERV_SERVICIOS`
*   `MESA_MESAS`
*   `COLA_COLA`

Además, es necesario configurar los datos de conexión (URL, usuario, contraseña) en el archivo de propiedades que utiliza `PropertiesDAO`.

---

## Compilación y Ejecución

### 1. Compilar el proyecto

Abre una terminal en el directorio raíz del proyecto (donde se encuentra el archivo `build.xml`) y ejecuta el siguiente comando para compilar y empaquetar la aplicación en un archivo `.jar`:

```bash
ant
```

Esto generará el archivo `ServidorTurno.jar` (o el nombre definido en tu `build.xml`) en el directorio `dist`.

### 2. Ejecutar la aplicación

Una vez compilado, puedes ejecutar la aplicación con el siguiente comando:

```bash
java -jar dist/ServidorTurno.jar
```

Al ejecutarse, se iniciará el servidor de sockets en segundo plano y se mostrará la ventana del "Monitor de Turnos".


