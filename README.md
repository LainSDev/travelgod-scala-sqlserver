# TravelGod — Sistema de Gestión de Agencia de Viajes (Java, Scala y SQL Server)

Aplicación de gestión para `travelgod` (categorías, clientes, paquetes, reservas, pagos y usuarios), evolucionada desde un proyecto Ant a Maven integrando **Scala 3.3.4**, pruebas con **JUnit 5** y persistencia relacional en **SQL Server** vía JDBC.

## Tecnologías y versiones fijadas
- **JDK:** Java 21 / 24 (compilación conjunta con bytecode objetivo `release 21`)
- **Scala:** Scala 3.3.4 (`scala3-library_3` + `scala-maven-plugin`)
- **Base de datos:** Microsoft SQL Server (`mssql-jdbc`)
- **Pruebas:** JUnit 5 (`junit-jupiter` + `maven-surefire-plugin`)
- **Entorno:** Apache Maven y Apache NetBeans

## Estructura del proyecto
- `src/main/java/travelgod/main/`: punto de entrada (`Principal.java`).
- `src/main/java/travelgod/modelo/`: entidades de dominio en Scala 3 (`Categoria.scala`, `Cliente.scala`, `Pago.scala`, `Paquete.scala`, `Reserva.scala`, `Usuario.scala`).
- `src/main/java/travelgod/conexion/`: gestión de conexión JDBC (`ConexionSQLServer.java`).
- `src/main/java/travelgod/DAO/`: acceso a datos y operaciones CRUD contra SQL Server.
- `src/main/java/travelgod/vista/`: menús interactivos por módulo (`MenuPrincipal`, `MenuMantenimiento`, `MenuProcesos`, `MenuReportes`).
- `src/main/java/travelgod/util/`: validadores y utilidades de consola.
- `src/main/resources/`: plantilla de configuración (`config.properties.example`). `config.properties` está ignorado en Git para proteger credenciales locales.
- `src/test/java/`: pruebas unitarias con JUnit 5.
- `.env.example`: plantilla de variables de entorno sin credenciales reales (`.env` está ignorado en Git).
- `db/`: esquema de base de datos (`schema.sql`) para crear tablas y datos de prueba en SQL Server.

## Cómo ejecutarlo en local
1. **Preparar SQL Server:**
   - Crea la base de datos ejecutando `db/schema.sql` en SSMS.
   - Verifica en **SQL Server Configuration Manager** que el servicio `SQL Server` esté en ejecución (**Running**) y que el protocolo **TCP/IP** esté habilitado (**Enabled**) escuchando en el puerto **1433**.
2. **Configurar credenciales y entorno:**
   - Copia `src/main/resources/config.properties.example` como `src/main/resources/config.properties` y completa tus datos locales:
     ```properties
     db.url=jdbc:sqlserver://localhost:1433;databaseName=TravelGodDB;encrypt=true;trustServerCertificate=true;
     db.user=TU_USUARIO
     db.password=TU_CONTRASEÑA
     ```
   - Si utilizas variables de entorno, copia `.env.example` como `.env` y completa los valores correspondientes sin subir `.env` al repositorio.
3. **Compilar y ejecutar:**
   - Desde NetBeans: abre el proyecto, ejecuta **Clean and Build** y corre `Principal.java`.
   - Desde consola:
     ```bash
     mvn clean compile
     mvn test
     mvn exec:java -Dexec.mainClass="travelgod.main.Principal"
     ```

## Registro de avances
- **Avance 1:** Migración inicial de Ant a Maven, reorganización de paquetes `travelgod.*` y preparación del entorno híbrido Java + Scala.
- **Avance 2:** Configuración de compilación conjunta (`scala-maven-plugin` con Scala 3.3.4 y `release 21`), validación de login y conexión JDBC operativa contra SQL Server (`TravelGodDB`) con consultas y reportes funcionales.
- **Próximo paso (Avance 3):** Integración del núcleo adaptativo con contrato `Strategy<I, O>`, implementaciones intercambiables en Java y Scala, selección dinámica mediante Java Reflection y batería de pruebas en JUnit 5.