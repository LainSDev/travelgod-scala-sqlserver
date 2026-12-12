# Diagramas de Arquitectura — TravelGod

## 1. Arquitectura General y Núcleo Adaptativo

```mermaid
flowchart TB
    subgraph Vista["Capa de Presentación (Java)"]
        MP["MenuPrincipal"]
        MProc["MenuProcesos\n(Reservas + Simulación Adaptativa)"]
    end

    subgraph Persistencia["Persistencia y Dominio"]
        DAO["DAO (JDBC)"]
        SQLS[("SQL Server\nTravelGodDB")]
        MOD["Modelos Scala 3\n(travelgod.modelo)"]
    end

    subgraph Adaptativo["Núcleo Adaptativo (Java + Scala 3)"]
        SEL["SelectorAdaptativo\n(2 métricas, 2 reglas)"]
        REF["CargadorEstrategiaReflection\n(Class.forName + newInstance)"]
        API["Strategy<I, O>\nContextoAdaptacion\nResultadoEstrategia"]
        J1["EstrategiaRapida (Java)"]
        J2["EstrategiaSegura (Java)"]
        S1["EstrategiaPrecisa (Scala 3)"]
    end

    MP --> MProc
    MProc --> DAO --> SQLS
    DAO --> MOD
    MProc --> SEL
    SEL --> REF
    REF -.->|"Reflection"| J1
    REF -.->|"Reflection"| J2
    REF -.->|"Reflection"| S1
    J1 -.-> API
    J2 -.-> API
    S1 -.-> API
```

## 2. Flujo de Selección Dinámica (Secuencia)

```mermaid
sequenceDiagram
    participant U as Usuario / JUnit 5
    participant S as SelectorAdaptativo
    participant R as CargadorEstrategiaReflection
    participant E as Strategy (Java o Scala 3)

    U->>S: resolver(contexto, montoBase)
    S->>S: evaluar métricas (cantidad, latenciaMs) y reglas
    S->>R: cargar(nombreClase)
    R-->>S: instancia Strategy
    S->>E: supports(contexto)
    E-->>S: true
    S->>E: execute(montoBase)
    E-->>S: ResultadoEstrategia
    S-->>U: ResultadoEstrategia (valor, id, motivo)
```