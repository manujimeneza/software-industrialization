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