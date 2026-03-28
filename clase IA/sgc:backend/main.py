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