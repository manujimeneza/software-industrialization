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
