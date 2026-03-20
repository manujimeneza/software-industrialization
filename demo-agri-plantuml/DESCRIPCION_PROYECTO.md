# Demo Agri-PlantUML: Model-Driven Engineering con Java y Maven

**Asignatura**: Industrialización de Software
**Fecha**: Marzo 2026
**Rama activa**: `001-plantuml-task-manager`

---

## 1. Resumen Ejecutivo

Este proyecto es una demostración académica de **Model-Driven Engineering (MDE)**: un pipeline automatizado que toma un diagrama de clases PlantUML como única fuente de verdad y genera automáticamente las clases Java del dominio de la aplicación, sin intervención manual.

El flujo completo —desde el `.puml` hasta un JAR ejecutable— se orquesta con un único comando Maven (`mvn package`), lo que ilustra cómo la industrialización del software puede aplicarse al ciclo de vida completo del código fuente, empezando desde el modelo.

---

## 2. Contexto Académico

### Asignatura: Industrialización de Software

La industrialización del software busca aplicar principios de ingeniería de producción al desarrollo: automatización, repetibilidad, trazabilidad y reducción del error humano. Model-Driven Engineering es una de sus expresiones más directas.

### ¿Qué es MDE?

Model-Driven Engineering (MDE) es un paradigma donde los **modelos** (no el código fuente) son los artefactos de primera clase del desarrollo. El código se deriva de los modelos mediante transformaciones automáticas.

```
       Modelo                Transformación               Código
  [domain.puml]  ─────────────────────────────►  [Agricultor.java]
  (fuente de verdad)    (CodeGenerator + Velocity)    (artefacto derivado)
```

### ¿Por qué PlantUML como fuente de verdad?

PlantUML permite definir modelos UML en texto plano (ideal para control de versiones con git) y exportarlos a XMI, el formato estándar de intercambio de modelos UML. Esto lo convierte en una herramienta MDE accesible sin necesidad de un IDE especializado.

> **Regla del proyecto**: nunca editar los archivos en `src/main/java/.../model/` directamente. Siempre modificar `model/domain.puml` y regenerar.

---

## 3. Arquitectura General

```
┌─────────────────────────────────────────────────────────────────────┐
│                         PIPELINE MDE                                │
│                                                                     │
│  model/domain.puml                                                  │
│        │                                                            │
│        │  plantuml -txmi                   (manual / pre-build)     │
│        ▼                                                            │
│  model/domain.xmi                                                   │
│        │                                                            │
│        │  CodeGenerator.java               (generate-sources phase) │
│        │  + codegen/templates/Entity.java.vm                        │
│        ▼                                                            │
│  src/main/java/.../model/                                           │
│        ├── Agricultor.java   @Generated                             │
│        ├── Parcela.java      @Generated                             │
│        ├── Cultivo.java      @Generated                             │
│        └── Cosecha.java      @Generated                             │
│        │                                                            │
│        │  maven-compiler-plugin            (compile phase)          │
│        ▼                                                            │
│  target/classes/                                                    │
│        │                                                            │
│        │  maven-shade-plugin               (package phase)          │
│        ▼                                                            │
│  target/taskmanager-1.0.0.jar                                       │
└─────────────────────────────────────────────────────────────────────┘
```

---

## 4. Pipeline MDE Detallado

### Paso 1: Editar el diagrama PlantUML

El desarrollador modifica únicamente `model/domain.puml`. Este archivo es el **único punto de entrada** para cambios en el modelo de dominio.

```plantuml
@startuml domain

' Smart Farming — Modelo de Dominio
' Fuente de verdad MDE — no editar las clases Java generadas

enum EstadoCultivo {
    SEMBRADO
    EN_CRECIMIENTO
    LISTO_PARA_COSECHAR
    COSECHADO
}

class Agricultor {
    - id : Long
    - nombre : String
    - email : String
    - telefono : String
}

class Parcela {
    - id : Long
    - nombre : String
    - hectareas : Double
    - tipoSuelo : TipoSuelo
    - ubicacion : String
}

Agricultor "1" --> "0..*" Parcela : administra
Parcela "1" --> "0..*" Cultivo : contiene

@enduml
```

### Paso 2: Exportar a XMI

PlantUML exporta el diagrama a XMI 1.1 (formato estándar de intercambio UML):

```bash
java -jar plantuml.jar -txmi model/domain.puml
# Resultado: model/domain.xmi
```

El XMI resultante es XML bien formado que puede procesarse con parsers estándar. Por ejemplo, la clase `Agricultor` se representa así en el XMI:

```xml
<UML:Class name="Agricultor" xmi.id="cl0004">
    <UML:Classifier.feature>
        <UML:Attribute name="id : Long" visibility="private" xmi.id="att19"/>
        <UML:Attribute name="nombre : String" visibility="private" xmi.id="att20"/>
        <UML:Attribute name="email : String" visibility="private" xmi.id="att21"/>
        <UML:Attribute name="telefono : String" visibility="private" xmi.id="att22"/>
    </UML:Classifier.feature>
</UML:Class>
```

### Paso 3: Generación de código

`CodeGenerator.java` lee el XMI con el parser DOM de Java, extrae las clases UML y aplica la plantilla `Entity.java.vm` de Apache Velocity para generar una clase Java por cada entidad del modelo.

El proceso en pseudocódigo:

```
Para cada UML:Class en domain.xmi:
    1. Extraer nombre de la clase
    2. Extraer atributos (nombre, tipo)
    3. Instanciar VelocityContext con {className, fields, packageName}
    4. Renderizar Entity.java.vm con ese contexto
    5. Escribir el resultado en src/main/java/.../model/{ClassName}.java
```

### Paso 4: Compilación Maven

Maven compila todo el código fuente del proyecto (`src/main/java/`), que incluye tanto las clases generadas como el resto de la aplicación (servicios, CLI):

```bash
mvn compile
```

### Paso 5: JAR ejecutable

El plugin `maven-shade-plugin` empaqueta todas las dependencias en un único fat JAR ejecutable:

```bash
mvn package
java -jar target/taskmanager-1.0.0.jar --help
```

---

## 5. Modelo de Dominio Actual (Smart Farming)

El modelo actual implementado en `model/domain.puml` representa un sistema de agricultura inteligente con 4 clases y 2 enums:

```
┌──────────────┐         ┌────────────────┐         ┌─────────────────┐         ┌──────────────┐
│  Agricultor  │ 1   0..* │    Parcela     │ 1   0..* │    Cultivo      │ 1   0..* │   Cosecha    │
│──────────────│──────────│────────────────│──────────│─────────────────│──────────│──────────────│
│ - id: Long   │administra│ - id: Long     │ contiene │ - id: Long      │ produce  │ - id: Long   │
│ - nombre     │          │ - nombre       │          │ - nombre        │          │ - fecha      │
│ - email      │          │ - hectareas    │          │ - variedad      │          │ - cantidadKg │
│ - telefono   │          │ - tipoSuelo    │          │ - fechaSiembra  │          │ - calidad    │
└──────────────┘          │ - ubicacion    │          │ - estado        │          │ - observ.    │
                          └────────────────┘          │ - tempIdeal     │          └──────────────┘
                                                      └─────────────────┘

Enums: EstadoCultivo {SEMBRADO, EN_CRECIMIENTO, LISTO_PARA_COSECHAR, COSECHADO}
       TipoSuelo    {ARCILLOSO, ARENOSO, LIMOSO, FRANCO}
```

### Modelo de Dominio Objetivo (Feature 001: Task Manager)

La rama `001-plantuml-task-manager` migra el dominio hacia un gestor de tareas:

```plantuml
@startuml domain

enum EstadoTarea {
  PENDIENTE
  EN_PROGRESO
  COMPLETADA
}

class Usuario {
  - id: Long
  - nombre: String
  - email: String
}

class Proyecto {
  - id: Long
  - nombre: String
}

class Tarea {
  - id: Long
  - titulo: String
  - descripcion: String
  - estado: EstadoTarea
}

Proyecto "1" --> "0..*" Tarea : contiene
Usuario  "1" --> "0..*" Tarea : tiene asignadas

@enduml
```

**Máquina de estados de `EstadoTarea`**:

```
[PENDIENTE] ──────► [EN_PROGRESO] ──────► [COMPLETADA]
```

Las transiciones inversas están prohibidas por diseño. El servicio valida cada transición y lanza una excepción con mensaje descriptivo si se intenta una transición inválida.

---

## 6. Stack Tecnológico

| Tecnología | Versión | Rol en el proyecto |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Maven | 3.9+ | Orquestador del pipeline |
| Apache Velocity | 2.3 | Motor de plantillas para generación de código |
| PlantUML | 1.2024.x | Herramienta de modelado y exportación XMI |
| picocli | 4.7.5 | Parsing de argumentos CLI |
| JUnit 5 | 5.10.0 | Framework de testing |
| DOM (javax.xml) | JDK built-in | Parser XMI en CodeGenerator |

---

## 7. Piezas Clave del Código

### 7.1 CodeGenerator.java — El generador MDE

`CodeGenerator.java` es el corazón del pipeline. Recibe 4 argumentos por línea de comandos y orquesta la transformación XMI → Java:

```java
// --- 1. Parsear el XMI con DOM ---
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
factory.setNamespaceAware(false);
Document doc = factory.newDocumentBuilder().parse(new File(xmiPath));

// --- 2. Inicializar Velocity ---
VelocityEngine velocity = new VelocityEngine();
// ... configuración del FileResourceLoader ...
Template template = velocity.getTemplate("Entity.java.vm", "UTF-8");

// --- 3. Iterar clases UML y generar una clase Java por cada una ---
NodeList classes = doc.getElementsByTagName("UML:Class");
for (int i = 0; i < classes.getLength(); i++) {
    Element cls = (Element) classes.item(i);
    String className = cls.getAttribute("name");

    List<FieldInfo> fields = extractFields(cls, doc);

    VelocityContext context = new VelocityContext();
    context.put("packageName", packageName);
    context.put("className",   className);
    context.put("fields",      fields);

    // Renderizar y escribir el archivo .java
    StringWriter writer = new StringWriter();
    template.merge(context, writer);
    new FileWriter(new File(outputDir, className + ".java"))
        .write(writer.toString());
}
```

La clase auxiliar `FieldInfo` encapsula nombre, tipo, y nombre capitalizado de cada campo — los tres datos que necesita la plantilla Velocity para generar getters y setters.

### 7.2 Entity.java.vm — La plantilla Velocity

La plantilla define la estructura de cada clase generada usando la sintaxis `$variable` y `#foreach` de Velocity:

```velocity
package ${packageName};

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 */
@Generated("CodeGenerator")
public class ${className} {

#foreach($field in $fields)
    private ${field.type} ${field.name};
#end

    /** Constructor por defecto requerido por el generador. */
    public ${className}() {}

    /** Constructor completo. */
    public ${className}(#foreach($field in $fields)${field.type} ${field.name}#if($foreach.hasNext), #end#end) {
#foreach($field in $fields)
        this.${field.name} = ${field.name};
#end
    }

#foreach($field in $fields)
    public ${field.type} get${field.capitalName}() { return ${field.name}; }
    public void set${field.capitalName}(${field.type} ${field.name}) { this.${field.name} = ${field.name}; }
#end

    @Override
    public String toString() { ... }
}
```

**Resultado**: para la clase `Agricultor` con 4 campos, la plantilla genera un `.java` completo con constructor, 4 getters y 4 setters. Sin intervención humana.

### 7.3 pom.xml — El pipeline como configuración Maven

El `pom.xml` configura 5 plugins que forman el pipeline completo:

```xml
<!-- Plugin 1: Copiar JARs de Velocity a codegen/lib -->
<plugin>
    <artifactId>maven-dependency-plugin</artifactId>
    <executions>
        <execution>
            <id>copy-velocity-jars</id>
            <phase>initialize</phase>        <!-- primera fase del build -->
            <goals><goal>copy-dependencies</goal></goals>
        </execution>
    </executions>
</plugin>

<!-- Plugin 2: Compilar y ejecutar CodeGenerator en generate-sources -->
<plugin>
    <artifactId>exec-maven-plugin</artifactId>
    <executions>
        <!-- 2a: compilar CodeGenerator.java -->
        <execution>
            <id>compile-codegen</id>
            <phase>generate-sources</phase>
            <goals><goal>exec</goal></goals>
            <configuration>
                <executable>bash</executable>
                <arguments>
                    <argument>-c</argument>
                    <argument>
                        mkdir -p ${codegen.classes} &amp;&amp;
                        javac -cp "${codegen.lib}/*" -d ${codegen.classes}
                              ${project.basedir}/codegen/src/CodeGenerator.java
                    </argument>
                </arguments>
            </configuration>
        </execution>

        <!-- 2b: ejecutar CodeGenerator → genera *.java del dominio -->
        <execution>
            <id>run-codegen</id>
            <phase>generate-sources</phase>
            <goals><goal>exec</goal></goals>
            <configuration>
                <executable>java</executable>
                <arguments>
                    <argument>CodeGenerator</argument>
                    <argument>${project.basedir}/model/domain.xmi</argument>
                    <argument>${project.basedir}/codegen/templates/Entity.java.vm</argument>
                    <argument>${project.basedir}/src/main/java/com/demo/taskmanager/model</argument>
                    <argument>com.demo.taskmanager.model</argument>
                </arguments>
            </configuration>
        </execution>
    </executions>
</plugin>

<!-- Plugin 3: maven-compiler-plugin (Java 17) -->
<!-- Plugin 4: maven-shade-plugin (fat JAR con main=com.demo.taskmanager.cli.Main) -->
<!-- Plugin 5: maven-surefire-plugin (JUnit 5) -->
```

**El ciclo de vida Maven completo**:

```
initialize        → copia JARs de Velocity a codegen/lib
generate-sources  → compila CodeGenerator.java
                  → ejecuta CodeGenerator: domain.xmi → model/*.java
compile           → compila src/main/java/ (incluye el código generado)
test              → ejecuta JUnit 5
package           → fat JAR con maven-shade-plugin
```

---

## 8. Estructura del Proyecto

```
demo-agri-plantuml/
│
├── model/
│   ├── domain.puml          ← FUENTE DE VERDAD (editar aquí)
│   └── domain.xmi           ← generado por plantuml -txmi (no editar)
│
├── codegen/
│   ├── src/
│   │   └── CodeGenerator.java  ← generador MDE (lee XMI, escribe Java)
│   ├── templates/
│   │   └── Entity.java.vm      ← plantilla Velocity para clases de dominio
│   ├── lib/                    ← JARs de Velocity (copiados por Maven)
│   └── classes/                ← CodeGenerator.class compilado
│
├── src/main/java/com/demo/taskmanager/
│   ├── model/               ← clases generadas (@Generated, no editar)
│   │   ├── Agricultor.java
│   │   ├── Parcela.java
│   │   ├── Cultivo.java
│   │   └── Cosecha.java
│   ├── service/             ← lógica de negocio (a implementar en Feature 001)
│   └── cli/                 ← interfaz de línea de comandos con picocli
│       └── Main.java
│
├── src/test/java/           ← tests JUnit 5
│
├── target/
│   └── taskmanager-1.0.0.jar  ← fat JAR ejecutable
│
└── pom.xml                  ← orquestador del pipeline completo
```

---

## 9. Cómo Ejecutarlo

### Prerrequisitos

- Java 17+
- Maven 3.9+
- PlantUML JAR (para regenerar el XMI si se modifica el `.puml`)

### Ejecución completa del pipeline

```bash
# 1. Clonar el repositorio
git clone <repo-url>
cd demo-agri-plantuml

# 2. (Opcional) Si se modifica domain.puml, regenerar el XMI:
java -jar plantuml.jar -txmi model/domain.puml

# 3. Compilar y empaquetar (incluye la generación de código)
mvn package

# 4. Verificar las clases generadas
ls src/main/java/com/demo/taskmanager/model/
# Agricultor.java  Cosecha.java  Cultivo.java  EstadoCultivo.java  Parcela.java  TipoSuelo.java

# 5. Ejecutar la aplicación
java -jar target/taskmanager-1.0.0.jar --help
```

### Observar el pipeline en acción

Para ver explícitamente la fase de generación de código:

```bash
mvn generate-sources
# Salida esperada:
# [CodeGenerator] Leyendo XMI: .../model/domain.xmi
# [CodeGenerator] Plantilla:   .../codegen/templates/Entity.java.vm
# [CodeGenerator] Salida:      .../src/main/java/com/demo/taskmanager/model
# [CodeGenerator] Paquete:     com.demo.taskmanager.model
# [CodeGenerator] Generado: .../model/Agricultor.java
# [CodeGenerator] Generado: .../model/Parcela.java
# [CodeGenerator] Generado: .../model/Cultivo.java
# [CodeGenerator] Generado: .../model/Cosecha.java
# [CodeGenerator] Completado. 4 clase(s) generada(s).
```

### Demo: añadir una nueva entidad al modelo

```bash
# 1. Editar model/domain.puml — añadir una nueva clase:
#    class Sensor {
#        - id : Long
#        - tipo : String
#        - valor : Double
#    }

# 2. Regenerar el XMI
java -jar plantuml.jar -txmi model/domain.puml

# 3. Ejecutar el pipeline
mvn package

# 4. Verificar: Sensor.java se ha generado automáticamente
cat src/main/java/com/demo/taskmanager/model/Sensor.java
```

---

## 10. Decisiones de Diseño

### ¿Por qué PlantUML en vez de Eclipse EMF?

Eclipse Modeling Framework (EMF) es la herramienta MDE más completa del ecosistema Java, pero requiere instalar Eclipse, aprender Ecore/OCL y configurar un entorno pesado. PlantUML es texto plano, se versiona en git como cualquier fichero, y su exportación XMI produce un formato estándar compatible con el mismo pipeline. Para un demo académico, la accesibilidad supera a la potencia.

### ¿Por qué Velocity en vez de Acceleo o Xtext?

Acceleo es el motor de transformaciones estándar de Eclipse MDE (basado en OCL y MTL), y Xtext permite definir gramáticas completas para DSLs. Ambas son herramientas profesionales con curvas de aprendizaje significativas. Apache Velocity es un motor de plantillas de propósito general: sin magia, sin convenciones ocultas, el flujo de datos entre el generador y la plantilla es completamente explícito. Ideal para demostrar el concepto sin oscurecer el mecanismo.

### ¿Por qué DOM en vez de JAXB?

JAXB (Jakarta XML Binding) requiere generar clases de binding o anotar POJOs para cada esquema XML. El XMI de PlantUML no tiene un esquema público estable. Con DOM, el parser es genérico y resistente a variaciones menores del formato XMI entre versiones de PlantUML. Para las 3-4 clases de un modelo académico, DOM es suficiente y no requiere generación previa de código.

### ¿Por qué `exec-maven-plugin` en vez de un plugin Maven personalizado?

Un plugin Maven personalizado (`maven-plugin`) requiere una estructura de proyecto separada, anotaciones específicas y publicación en un repositorio Maven. El `exec-maven-plugin` permite ejecutar cualquier programa Java o shell como parte del ciclo de vida de Maven con configuración declarativa en el `pom.xml`. Para un demo, el resultado es equivalente con mucho menos boilerplate.

### ¿Por qué almacenamiento en memoria (sin base de datos)?

El objetivo del proyecto es demostrar el flujo MDE, no la persistencia. Un `HashMap<Long, Tarea>` en memoria es suficiente para los escenarios de demostración. Añadir una base de datos (incluso H2 embebida) añadiría complejidad de configuración que distraería del mensaje principal: **el modelo UML como fuente de verdad**.

---

## 11. Limitaciones y Trabajo Futuro

### Limitaciones actuales

| Limitación | Descripción |
|---|---|
| Sin persistencia | Los datos se pierden al cerrar la JVM. No hay serialización ni base de datos. |
| Enums no generados | El generador produce clases `@Generated` para los enums del XMI, pero no archivos `enum` Java reales. Requieren implementación manual. |
| Sin relaciones en código | Las asociaciones UML (`Agricultor --> Parcela`) no se reflejan en las clases generadas. Solo se generan los atributos primitivos. |
| XMI dependiente de versión | El formato XMI varía entre versiones de PlantUML. El parser DOM está ajustado a la versión 1.2024.x. |

### Feature 001 (en desarrollo): Task Manager

La rama `001-plantuml-task-manager` implementa:

1. **Migración del modelo**: cambiar el dominio Smart Farming por el gestor de tareas (`Tarea`, `Proyecto`, `Usuario`, `EstadoTarea`).
2. **Capa de servicio**: `TaskService` con lógica de negocio y validación de transiciones de estado.
3. **CLI con picocli**: comandos `task create`, `task list`, `task update-status` usando `Main.java`.
4. **Tests JUnit 5**: cobertura de los casos de uso principales y de la máquina de estados.

### Posibles mejoras futuras

- Soporte completo de enums en la generación de código
- Generación de relaciones como campos de referencia (`List<Tarea> tareas`)
- Persistencia ligera (serialización JSON con Jackson)
- Validación del XMI contra el esquema UML 1.3
- Soporte multi-diagrama (varios `.puml` → un único modelo XMI combinado)

---

## 12. Resumen del Valor Académico

Este proyecto demuestra en un entorno mínimo y reproducible los siguientes principios de MDE e industrialización del software:

| Principio | Cómo se aplica |
|---|---|
| **Modelo como fuente de verdad** | `domain.puml` es el único artefacto editable para cambios de dominio |
| **Transformación automática** | `CodeGenerator.java` + Velocity: M2C (Model to Code) sin intervención manual |
| **Trazabilidad** | `@Generated("CodeGenerator")` marca el origen de cada clase; el XMI es el intermediario auditable |
| **Pipeline reproducible** | `mvn package` reproduce el artefacto completo desde cero en cualquier máquina |
| **Separación de concerns** | El modelo (`.puml`), la transformación (`codegen/`) y la aplicación (`src/`) son capas independientes |
| **Bajo acoplamiento de herramientas** | PlantUML exporta XMI estándar; Velocity es agnóstico al dominio; Maven orquesta sin conocer el negocio |
