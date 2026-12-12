# TravelGod — Sistema de Gestión de Agencia de Viajes (Java, Scala y SQL Server)

Aplicación de gestión para `travelgod` (categorías, clientes, paquetes, reservas, pagos y usuarios), evolucionada desde un proyecto Ant a Maven integrando **Scala 3.3.4**, un **núcleo adaptativo con Java Reflection**, pruebas con **JUnit 5**, diagramas de arquitectura en **Mermaid** y persistencia relacional en **SQL Server** vía JDBC.

## Tecnologías y versiones fijadas
- **JDK:** Java 21 / 24 (compilación conjunta con bytecode objetivo `release 21`)
- **Scala:** Scala 3.3.4 (`scala3-library_3` + `scala-maven-plugin`)
- **Base de datos:** Microsoft SQL Server (`mssql-jdbc`)
- **Pruebas:** JUnit 5 (`junit-jupiter` + `maven-surefire-plugin`)
- **Documentación y diagramas:** Mermaid (`docs/diagrams/`), Doxygen (`Doxyfile`) y `README.md`
- **Entorno:** Apache Maven y Apache NetBeans (`nbactions.xml`)

## Estructura del proyecto
- `src/main/java/travelgod/main/`: punto de entrada (`Principal.java`).
- `src/main/java/travelgod/modelo/`: entidades de dominio en Scala 3 (`Categoria.scala`, `Cliente.scala`, `Pago.scala`, `Paquete.scala`, `Reserva.scala`, `Usuario.scala`).
- `src/main/java/travelgod/conexion/`: gestión de conexión JDBC (`ConexionSQLServer.java`).
- `src/main/java/travelgod/DAO/`: acceso a datos y operaciones CRUD contra SQL Server.
- `src/main/java/travelgod/vista/`: menús interactivos por módulo (`MenuPrincipal`, `MenuMantenimiento`, `MenuProcesos` con cotización/simulación adaptativa y reserva dinámica, `MenuReportes`).
- `src/main/java/travelgod/util/`: validadores y utilidades de consola.
- `src/main/java/travelgod/adaptativo/api/`: contrato `Strategy<I, O>`, `ContextoAdaptacion` y `ResultadoEstrategia`.
- `src/main/java/travelgod/adaptativo/core/`: selector con 2 métricas y 2 reglas (`SelectorAdaptativo.java`) y cargador dinámico con Java Reflection (`CargadorEstrategiaReflection.java`).
- `src/main/java/travelgod/adaptativo/plugins/java/`: estrategias en Java (`EstrategiaRapida.java`, `EstrategiaSegura.java`).
- `src/main/java/travelgod/adaptativo/plugins/scala/`: estrategia en Scala 3 (`EstrategiaPrecisa.scala`).
- `src/main/resources/`: plantilla de configuración (`config.properties.example`). `config.properties` está ignorado en Git para proteger credenciales locales.
- `src/test/java/`: pruebas unitarias y de integración con JUnit 5 (`travelgod/adaptativo/SelectorAdaptativoTest.java` e `IntegracionAdaptativaTest.java`).
- `docs/diagrams/`: diagramas de arquitectura general y flujo de secuencia en Mermaid (`arquitectura.md`).
- `Doxyfile`: configuración de Doxygen para generación de documentación técnica del código fuente Java y Scala.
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
3. **Compilar, probar y ejecutar:**
   - Desde NetBeans: abre el proyecto, ejecuta **Clean and Build**, **Test** para correr JUnit 5 y ejecuta `Principal.java`.
   - Desde consola (o usando el `mvn.cmd` incluido en NetBeans):
     ```bash
     mvn clean verify
     mvn exec:java -Dexec.mainClass="travelgod.main.Principal"
     ```
4. **Documentación y diagramas:**
   - Los diagramas de arquitectura y flujo de selección dinámica se visualizan directamente en GitHub abriendo `docs/diagrams/arquitectura.md`.
   - Para generar documentación HTML con Doxygen (opcional): `doxygen Doxyfile`.

## Registro de avances
- **Avance 1:** Migración inicial de Ant a Maven, reorganización de paquetes `travelgod.*` y preparación del entorno híbrido Java + Scala.
- **Avance 2:** Configuración de compilación conjunta (`scala-maven-plugin` con Scala 3.3.4 y `release 21`), validación de login y conexión JDBC operativa contra SQL Server (`TravelGodDB`) con consultas y reportes funcionales.
- **Avance 3:** Implementación del núcleo adaptativo con contrato `Strategy<I, O>`, dos estrategias en Java (`EstrategiaRapida`, `EstrategiaSegura`) y una en Scala 3 (`EstrategiaPrecisa`), selección dinámica por 2 métricas y 2 reglas mediante Java Reflection (`SelectorAdaptativo` y `CargadorEstrategiaReflection`) e integración en `MenuProcesos`.
- **Avance 4:** Implementación y verificación exitosa de pruebas unitarias y de integración con JUnit 5 (`SelectorAdaptativoTest` e `IntegracionAdaptativaTest`) en `src/test/java/` mediante Surefire (`BUILD SUCCESS`, `0` fallos).
- **Avance 5 (Cierre):** Incorporación de diagramas Mermaid en `docs/diagrams/arquitectura.md`, configuración de `Doxyfile` y actualización final de `README.md`.