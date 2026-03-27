package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Modelo {

    private Long id;
    private String nombre;
    private String version;

    /** Constructor por defecto requerido por el generador. */
    public Modelo() {}

    /** Constructor completo. */
    public Modelo(Long id, String nombre, String version) {
        this.id = id;
        this.nombre = nombre;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "Modelo{" +
                "id=" + id + ", " +

                "nombre=" + nombre + ", " +

                "version=" + version + "}";

    }
}
