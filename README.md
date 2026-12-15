Sistema de Gestión de Taller Mecánico

Descripción

Aplicación de escritorio desarrollada en Java para administrar las operaciones de un taller mecánico.

Funcionalidades

* Gestión de clientes.
* Gestión de vehículos.
* Gestión de servicios.
* Gestión de órdenes de trabajo.
* Gestión de detalles de órdenes.

Tecnologías utilizadas

* Java 21.
* JavaFX 21.0.6.
* Maven.
* MySQL.
* JDBC.

Estructura del proyecto

El proyecto utiliza una arquitectura organizada en las siguientes capas:

* Model: clases del modelo.
* DAO: acceso a datos.
* Repository: centralización de operaciones.
* Controller: control de las vistas.
* View: interfaces gráficas FXML.
* Config y conexión: configuración y conexión a la base de datos.

Base de datos

La base de datos utilizada es taller_mecanico. El script de creación se encuentra en taller_mecanico.sql.

Ejecución

1. Abrir el proyecto desde IntelliJ IDEA.
2. Cargar las dependencias de Maven.
3. Crear la base de datos ejecutando el script SQL.
4. Configurar la conexión a MySQL.
5. Ejecutar el objetivo javafx:run de Maven.

Modelo entidad-relación

El proyecto incluye el modelo entidad-relación en los archivos MER_TallerMecanico.png y MER_TallerMecanico.drawio.

Integrantes

* Roodensley Pierre.
* Michelle Arcila.
