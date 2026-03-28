# Lab 5.1 — SGC: Sistema de Gestión de Convocatorias
## Solución completa paso a paso

---

## Paso 1: Historias de Usuario

| ID | Historia de Usuario |
|----|---------------------|
| HU-SGC01 | Gestionar planta de cargos |
| HU-SGC02 | Detallar cargo |
| HU-SGC03 | Gestionar convocatorias |
| HU-SGC04 | Ver convocatorias |
| HU-SGC05 | Postularse a convocatoria |
| HU-SGC06 | Revisar convocatoria |
| HU-SGC07 | Revisar postulación |
| HU-SGC08 | Generar perfiles del candidato |
| HU-SGC09 | Ver perfiles del candidato |

---

## Paso 2: Modelo de Dominio (Formato Tabular)

### Entidad: Cargo

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único del cargo |
| codigo | String | Código interno del cargo |
| nombre | String | Nombre del cargo |
| mision | String | Misión o propósito del cargo |
| nivel | String | Nivel jerárquico (ej. junior, senior, lead) |
| area | String | Área o departamento al que pertenece |
| estado | Boolean | Indica si el cargo está activo |

---

### Entidad: DetalleCargo

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único del detalle |
| cargo_id | Integer (FK → Cargo) | Referencia al cargo al que pertenece |
| etiqueta | String | Nombre del campo en el formato de descripción |
| contenido | String | Valor o texto del campo |
| disposicion | String | Orientación del campo: "vertical" u "horizontal" |
| orden | Integer | Posición del campo dentro del formato |

---

### Entidad: Convocatoria

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único de la convocatoria |
| cargo_id | Integer (FK → Cargo) | Cargo al que aplica la convocatoria |
| titulo | String | Título de la convocatoria |
| descripcion | String | Descripción detallada de la convocatoria |
| fecha_inicio | Date | Fecha de apertura de la convocatoria |
| fecha_cierre | Date | Fecha límite de postulación |
| estado | String | Estado: borrador, publicada, cerrada, cancelada |

---

### Entidad: Candidato

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único del candidato |
| nombre | String | Nombre completo del candidato |
| email | String | Correo electrónico (único) |
| telefono | String | Número de teléfono de contacto |
| fecha_registro | Date | Fecha en que se registró en el sistema |

---

### Entidad: Postulacion

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único de la postulación |
| convocatoria_id | Integer (FK → Convocatoria) | Convocatoria a la que se postula |
| candidato_id | Integer (FK → Candidato) | Candidato que se postula |
| fecha_postulacion | Date | Fecha en que realizó la postulación |
| carta_motivacion | String | Carta o texto de motivación |
| estado | String | Estado: enviada, en_revision, aceptada, rechazada |

---

### Entidad: PerfilCandidato

| Atributo | Tipo | Descripción |
|----------|------|-------------|
| id | Integer (PK) | Identificador único del perfil |
| candidato_id | Integer (FK → Candidato) | Candidato al que pertenece el perfil |
| tipo | String | Tipo de perfil: educación, experiencia, habilidad, certificación |
| titulo | String | Título o nombre del perfil |
| descripcion | String | Descripción detallada |
| fecha_inicio | Date | Fecha de inicio (aplica para experiencia/educación) |
| fecha_fin | Date | Fecha de fin (null si vigente) |

---

### Tabla de Relaciones

| Entidad Origen | Relación | Entidad Destino | Cardinalidad | Descripción |
|----------------|----------|-----------------|--------------|-------------|
| Cargo | tiene | DetalleCargo | 1 a muchos | Un cargo puede tener varios detalles en su formato |
| Cargo | origina | Convocatoria | 1 a muchos | Un cargo puede tener varias convocatorias en el tiempo |
| Convocatoria | recibe | Postulacion | 1 a muchos | Una convocatoria puede recibir muchas postulaciones |
| Candidato | realiza | Postulacion | 1 a muchos | Un candidato puede postularse a varias convocatorias |
| Candidato | tiene | PerfilCandidato | 1 a muchos | Un candidato puede tener varios registros de perfil |


## Paso 4: Scripts SQL — Creación de tablas (PostgreSQL 16)

```sql
-- ============================================================
-- SGC: Sistema de Gestión de Convocatorias
-- Scripts de creación de tablas - PostgreSQL 16
-- ============================================================

CREATE TABLE cargos (
    id          SERIAL PRIMARY KEY,
    codigo      VARCHAR(20)  NOT NULL UNIQUE,
    nombre      VARCHAR(100) NOT NULL,
    mision      TEXT,
    nivel       VARCHAR(50),
    area        VARCHAR(100),
    estado      BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE detalles_cargo (
    id          SERIAL PRIMARY KEY,
    cargo_id    INTEGER      NOT NULL REFERENCES cargos(id) ON DELETE CASCADE,
    etiqueta    VARCHAR(100) NOT NULL,
    contenido   TEXT,
    disposicion VARCHAR(20)  NOT NULL CHECK (disposicion IN ('vertical', 'horizontal')),
    orden       INTEGER      NOT NULL DEFAULT 0
);

CREATE TABLE convocatorias (
    id            SERIAL PRIMARY KEY,
    cargo_id      INTEGER      NOT NULL REFERENCES cargos(id),
    titulo        VARCHAR(200) NOT NULL,
    descripcion   TEXT,
    fecha_inicio  DATE         NOT NULL,
    fecha_cierre  DATE         NOT NULL,
    estado        VARCHAR(20)  NOT NULL DEFAULT 'borrador'
                  CHECK (estado IN ('borrador', 'publicada', 'cerrada', 'cancelada'))
);

CREATE TABLE candidatos (
    id              SERIAL PRIMARY KEY,
    nombre          VARCHAR(150) NOT NULL,
    email           VARCHAR(150) NOT NULL UNIQUE,
    telefono        VARCHAR(20),
    fecha_registro  DATE         NOT NULL DEFAULT CURRENT_DATE
);

CREATE TABLE postulaciones (
    id                  SERIAL PRIMARY KEY,
    convocatoria_id     INTEGER     NOT NULL REFERENCES convocatorias(id),
    candidato_id        INTEGER     NOT NULL REFERENCES candidatos(id),
    fecha_postulacion   DATE        NOT NULL DEFAULT CURRENT_DATE,
    carta_motivacion    TEXT,
    estado              VARCHAR(20) NOT NULL DEFAULT 'enviada'
                        CHECK (estado IN ('enviada', 'en_revision', 'aceptada', 'rechazada')),
    UNIQUE (convocatoria_id, candidato_id)
);

CREATE TABLE perfiles_candidato (
    id           SERIAL PRIMARY KEY,
    candidato_id INTEGER      NOT NULL REFERENCES candidatos(id) ON DELETE CASCADE,
    tipo         VARCHAR(50)  NOT NULL
                 CHECK (tipo IN ('educacion', 'experiencia', 'habilidad', 'certificacion')),
    titulo       VARCHAR(200) NOT NULL,
    descripcion  TEXT,
    fecha_inicio DATE,
    fecha_fin    DATE
);
```

---

## Paso 5: Scripts SQL — Inserción de datos

```sql
-- ============================================================
-- Inserción de cargos
-- ============================================================

INSERT INTO cargos (codigo, nombre, mision, nivel, area, estado)
VALUES
(
  'ARQ-SW-001',
  'Arquitecto de Software',
  'Diseñar y supervisar la arquitectura técnica de los sistemas de información, garantizando la calidad, escalabilidad y alineación con los objetivos del negocio.',
  'Senior',
  'Tecnología',
  TRUE
),
(
  'PY-DEV-001',
  'Desarrollador Python',
  'Desarrollar, mantener y optimizar aplicaciones y servicios basados en Python, asegurando buenas prácticas de código y cumplimiento de los requerimientos funcionales.',
  'Medio',
  'Tecnología',
  TRUE
);

-- ============================================================
-- Inserción de detalles — Arquitecto de Software (cargo_id = 1)
-- ============================================================

INSERT INTO detalles_cargo (cargo_id, etiqueta, contenido, disposicion, orden)
VALUES
(1, 'Título del cargo',        'Arquitecto de Software',                                           'horizontal', 1),
(1, 'Área',                    'Tecnología',                                                       'horizontal', 2),
(1, 'Nivel',                   'Senior',                                                           'horizontal', 3),
(1, 'Misión del cargo',        'Diseñar y supervisar la arquitectura técnica de los sistemas.',    'vertical',   4),
(1, 'Formación académica',     'Ingeniería de Sistemas, Computación o afín. Posgrado deseable.',   'vertical',   5),
(1, 'Experiencia requerida',   'Mínimo 5 años en diseño de arquitecturas de software.',            'vertical',   6),
(1, 'Conocimientos técnicos',  'Microservicios, cloud (AWS/GCP/Azure), patrones de diseño, CI/CD.','vertical',   7),
(1, 'Habilidades blandas',     'Liderazgo técnico, comunicación, pensamiento sistémico.',          'vertical',   8);

-- ============================================================
-- Inserción de detalles — Desarrollador Python (cargo_id = 2)
-- ============================================================

INSERT INTO detalles_cargo (cargo_id, etiqueta, contenido, disposicion, orden)
VALUES
(2, 'Título del cargo',        'Desarrollador Python',                                             'horizontal', 1),
(2, 'Área',                    'Tecnología',                                                       'horizontal', 2),
(2, 'Nivel',                   'Medio',                                                            'horizontal', 3),
(2, 'Misión del cargo',        'Desarrollar y mantener aplicaciones y servicios en Python.',       'vertical',   4),
(2, 'Formación académica',     'Ingeniería de Sistemas, Computación, Matemáticas o afín.',         'vertical',   5),
(2, 'Experiencia requerida',   'Mínimo 2 años desarrollando en Python.',                           'vertical',   6),
(2, 'Conocimientos técnicos',  'Python 3.x, FastAPI/Django/Flask, SQL, Git, REST APIs.',           'vertical',   7),
(2, 'Habilidades blandas',     'Trabajo en equipo, atención al detalle, aprendizaje continuo.',    'vertical',   8);
```

---

## Paso 6: Backend — FastAPI 0.95.1

### Archivo 1: `db.py` — Conexión a la base de datos

```python
# db.py
import psycopg2

DB_CONFIG = {
    "host":     "localhost",
    "port":     5432,
    "dbname":   "sgc",
    "user":     "postgres",
    "password": "postgres"
}


def get_connection():
    return psycopg2.connect(**DB_CONFIG)
```

---

### Archivo 2: `controller.py` — Consulta de cargos

```python
# controller.py
from db import get_connection


def get_cargos():
    conn = get_connection()
    try:
        with conn.cursor() as cur:
            cur.execute(
                "SELECT id, codigo, nombre, mision, nivel, area, estado FROM cargos"
            )
            rows = cur.fetchall()
            columns = [desc[0] for desc in cur.description]
            return [dict(zip(columns, row)) for row in rows]
    finally:
        conn.close()
```

---

### Archivo 3: `main.py` — Servidor FastAPI

```python
# main.py
import uvicorn
from fastapi import FastAPI
from controller import get_cargos

app = FastAPI(title="SGC API", version="1.0.0")


@app.get("/cargos")
def listar_cargos():
    return get_cargos()


if __name__ == "__main__":
    uvicorn.run("main:app", host="0.0.0.0", port=8000, reload=True)
```

---

## Paso 7: Modificación del Backend — Agregar inserción de cargos

### `controller.py` actualizado

```python
# controller.py
from db import get_connection
from pydantic import BaseModel
from typing import Optional


class CargoIn(BaseModel):
    codigo: str
    nombre: str
    mision: Optional[str] = None
    nivel: Optional[str] = None
    area: Optional[str] = None
    estado: bool = True


def get_cargos():
    conn = get_connection()
    try:
        with conn.cursor() as cur:
            cur.execute(
                "SELECT id, codigo, nombre, mision, nivel, area, estado FROM cargos"
            )
            rows = cur.fetchall()
            columns = [desc[0] for desc in cur.description]
            return [dict(zip(columns, row)) for row in rows]
    finally:
        conn.close()


def insert_cargo(cargo: CargoIn):
    conn = get_connection()
    try:
        with conn.cursor() as cur:
            cur.execute(
                """
                INSERT INTO cargos (codigo, nombre, mision, nivel, area, estado)
                VALUES (%s, %s, %s, %s, %s, %s)
                RETURNING id
                """,
                (cargo.codigo, cargo.nombre, cargo.mision,
                 cargo.nivel, cargo.area, cargo.estado)
            )
            new_id = cur.fetchone()[0]
            conn.commit()
            return {"id": new_id, **cargo.dict()}
    finally:
        conn.close()
```

### `main.py` actualizado

```python
# main.py
import uvicorn
from fastapi import FastAPI
from controller import get_cargos, insert_cargo, CargoIn

app = FastAPI(title="SGC API", version="1.0.0")


@app.get("/cargos")
def listar_cargos():
    return get_cargos()


@app.post("/cargos", status_code=201)
def crear_cargo(cargo: CargoIn):
    return insert_cargo(cargo)


if __name__ == "__main__":
    uvicorn.run("main:app", host="0.0.0.0", port=8000, reload=True)
```

---

## Paso 8: Frontend — Flask 2.3.3

### Estructura de archivos

```
sgc_frontend/
├── app.py
├── controller.py
└── templates/
    ├── cargos_lista.html
    └── cargo_form.html
```

---

### `controller.py` (Flask)

```python
# controller.py
import requests

BACKEND_URL = "http://localhost:8000"


def obtener_cargos():
    response = requests.get(f"{BACKEND_URL}/cargos")
    response.raise_for_status()
    return response.json()


def insertar_cargo(datos: dict):
    response = requests.post(f"{BACKEND_URL}/cargos", json=datos)
    response.raise_for_status()
    return response.json()
```

---

### `app.py` (Flask)

```python
# app.py
from flask import Flask, render_template, request, redirect, url_for, flash
from controller import obtener_cargos, insertar_cargo

app = Flask(__name__)
app.secret_key = "sgc_secret_key"


@app.route("/cargos")
def listar_cargos():
    cargos = obtener_cargos()
    return render_template("cargos_lista.html", cargos=cargos)


@app.route("/cargos/nuevo", methods=["GET", "POST"])
def nuevo_cargo():
    if request.method == "POST":
        datos = {
            "codigo":  request.form["codigo"],
            "nombre":  request.form["nombre"],
            "mision":  request.form.get("mision", ""),
            "nivel":   request.form.get("nivel", ""),
            "area":    request.form.get("area", ""),
            "estado":  request.form.get("estado") == "on"
        }
        insertar_cargo(datos)
        flash("Cargo creado correctamente.", "success")
        return redirect(url_for("listar_cargos"))
    return render_template("cargo_form.html")


if __name__ == "__main__":
    app.run(debug=True, port=5000)
```

---

### `templates/cargos_lista.html`

```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGC — Planta de Cargos</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 2rem; }
        h1   { color: #343a40; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #dee2e6; padding: 8px 12px; text-align: left; }
        th { background-color: #495057; color: white; }
        tr:nth-child(even) { background-color: #f8f9fa; }
        .btn { padding: 8px 16px; background: #007bff; color: white;
               text-decoration: none; border-radius: 4px; }
        .flash { padding: 10px; background: #d4edda; color: #155724;
                 border-radius: 4px; margin-bottom: 1rem; }
    </style>
</head>
<body>
    <h1>Planta de Cargos</h1>

    {% with messages = get_flashed_messages(with_categories=true) %}
      {% for category, message in messages %}
        <div class="flash">{{ message }}</div>
      {% endfor %}
    {% endwith %}

    <a href="{{ url_for('nuevo_cargo') }}" class="btn">+ Nuevo Cargo</a>
    <br><br>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Código</th>
                <th>Nombre</th>
                <th>Nivel</th>
                <th>Área</th>
                <th>Estado</th>
            </tr>
        </thead>
        <tbody>
            {% for cargo in cargos %}
            <tr>
                <td>{{ cargo.id }}</td>
                <td>{{ cargo.codigo }}</td>
                <td>{{ cargo.nombre }}</td>
                <td>{{ cargo.nivel }}</td>
                <td>{{ cargo.area }}</td>
                <td>{{ "Activo" if cargo.estado else "Inactivo" }}</td>
            </tr>
            {% else %}
            <tr><td colspan="6">No hay cargos registrados.</td></tr>
            {% endfor %}
        </tbody>
    </table>
</body>
</html>
```

---

### `templates/cargo_form.html`

```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SGC — Nuevo Cargo</title>
    <style>
        body  { font-family: Arial, sans-serif; margin: 2rem; }
        h1    { color: #343a40; }
        label { display: block; margin-top: 1rem; font-weight: bold; }
        input[type="text"], textarea, select {
            width: 100%; padding: 8px; border: 1px solid #ced4da;
            border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; }
        .btn-submit { margin-top: 1.5rem; padding: 10px 20px; background: #28a745;
                      color: white; border: none; border-radius: 4px; cursor: pointer; }
        .btn-back   { margin-left: 1rem; padding: 10px 20px; background: #6c757d;
                      color: white; border: none; border-radius: 4px;
                      text-decoration: none; }
    </style>
</head>
<body>
    <h1>Nuevo Cargo</h1>

    <form method="POST" action="{{ url_for('nuevo_cargo') }}">

        <label for="codigo">Código *</label>
        <input type="text" id="codigo" name="codigo" required>

        <label for="nombre">Nombre *</label>
        <input type="text" id="nombre" name="nombre" required>

        <label for="mision">Misión</label>
        <textarea id="mision" name="mision"></textarea>

        <label for="nivel">Nivel</label>
        <input type="text" id="nivel" name="nivel" placeholder="Ej: Junior, Medio, Senior">

        <label for="area">Área</label>
        <input type="text" id="area" name="area" placeholder="Ej: Tecnología, Operaciones">

        <label>
            <input type="checkbox" name="estado" checked> Cargo activo
        </label>

        <br>
        <button type="submit" class="btn-submit">Guardar</button>
        <a href="{{ url_for('listar_cargos') }}" class="btn-back">Cancelar</a>

    </form>
</body>
</html>
```

---

## Resumen de dependencias

### Backend (FastAPI)
```
fastapi==0.95.1
uvicorn[standard]
psycopg2-binary
pydantic
```

### Frontend (Flask)
```
Flask==2.3.3
requests
```

### Instalación
```bash
# Backend
pip install fastapi==0.95.1 uvicorn psycopg2-binary

# Frontend
pip install Flask==2.3.3 requests

# Iniciar backend
python main.py

# Iniciar frontend (en otra terminal)
python app.py
```
