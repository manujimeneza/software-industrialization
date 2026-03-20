# Demo PlantUML Task Manager — Development Guidelines

Auto-generated from feature plan 001-plantuml-task-manager. Last updated: 2026-03-18

## Active Technologies

- **Language**: Java 17 + Maven 3.9
- **Code Generation**: Apache Velocity 2.3 (plantillas `.vm` → `.java`)
- **Domain Model**: PlantUML → XMI (fuente de verdad en `model/domain.puml`)
- **CLI Parsing**: picocli 4.x
- **Testing**: JUnit 5
- **Storage**: In-memory (colecciones Java, sin persistencia)

## Project Structure

```text
demo-plantuml/
├── model/
│   ├── domain.puml          # Fuente de verdad — editar aquí
│   └── domain.xmi           # Generado por plantuml -txmi
├── codegen/
│   ├── templates/
│   │   └── Entity.java.vm   # Plantilla Velocity
│   └── src/
│       └── CodeGenerator.java
├── src/
│   ├── main/java/com/demo/taskmanager/
│   │   ├── model/           # GENERADO — no editar
│   │   ├── service/         # Lógica de negocio
│   │   └── cli/             # Comandos CLI
│   └── test/java/com/demo/taskmanager/
│       └── service/
└── pom.xml
```

## Commands

```bash
# Exportar modelo PlantUML a XMI
java -jar plantuml.jar -txmi model/domain.puml

# Generar clases Java desde XMI
mvn generate-sources

# Compilar y empaquetar
mvn package

# Ejecutar CLI
java -jar target/taskmanager.jar task create --titulo "..." --proyecto-id 1 --usuario-id 1
java -jar target/taskmanager.jar task list
java -jar target/taskmanager.jar task status --id 1 --estado EN_PROGRESO
```

## Code Style

- Las clases en `model/` llevan `@Generated` — **nunca editarlas manualmente**
- El `service/` implementa la lógica de negocio incluyendo la máquina de estados de `EstadoTarea`
- Los comandos CLI se declaran con anotaciones picocli (`@Command`, `@Option`)
- Errores de validación van a `stderr`, salida normal a `stdout`

## Recent Changes

- **001-plantuml-task-manager** (2026-03-18): Setup inicial — modelo de dominio PlantUML, pipeline XMI→Velocity→Java, CLI con picocli para crear/listar/cambiar estado de tareas.

<!-- MANUAL ADDITIONS START -->
<!-- MANUAL ADDITIONS END -->
