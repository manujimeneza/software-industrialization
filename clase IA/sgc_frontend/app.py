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
