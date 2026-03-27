package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class DataSet {

    private Long id;
    private String nombre;
    private String fuente;
    private String formato;

    /** Constructor por defecto requerido por el generador. */
    public DataSet() {}

    /** Constructor completo. */
    public DataSet(Long id, String nombre, String fuente, String formato) {
        this.id = id;
        this.nombre = nombre;
        this.fuente = fuente;
        this.formato = formato;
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

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "DataSet{" +
                "id=" + id + ", " +

                "nombre=" + nombre + ", " +

                "fuente=" + fuente + ", " +

                "formato=" + formato + "}";

    }
}
