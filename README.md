# TravelGod - Sistema CRUD (Java 24, Scala y SQL Server)

Aplicación de gestión para `travelgod` (categorías, clientes, paquetes, reservas, pagos y usuarios), evolucionada desde un proyecto Ant a Maven integrando Scala y persistencia en SQL Server local[cite: 1].

## Tecnologías
* **Java 24** y **Scala** (compilación conjunta con Apache Maven)
* **SQL Server** (base de datos local)
* **Apache NetBeans**

## Estructura del proyecto
* `src/main/java`: menús, entrada principal (`Principal.java`), utilidades y clases de gestión/DAO.
* `src/main/scala`: modelos (`case class`) y lógica en Scala.
* `src/main/resources`: plantilla de configuración (`config.properties.example`).
* `database/`: script SQL (`script_travelgod.sql`) para crear tablas y datos de prueba en SQL Server.

## Cómo ejecutarlo en local
1. Crea la base de datos en SQL Server ejecutando `database/script_travelgod.sql`.
2. Copia `src/main/resources/config.properties.example` como `src/main/resources/config.properties` y completa tu conexión local.
3. Abre el proyecto en NetBeans con **JDK 24**, ejecuta **Clean and Build** y corre la aplicación.

## Registro de avances
* **Avance 1:** Migración inicial a Maven, integración con Scala y preparación para SQL Server.
