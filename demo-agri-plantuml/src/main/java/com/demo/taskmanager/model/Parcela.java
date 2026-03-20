package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Parcela {

    private Long id;
    private String nombre;
    private Double hectareas;
    private TipoSuelo tipoSuelo;
    private String ubicacion;

    /** Constructor por defecto requerido por el generador. */
    public Parcela() {}

    /** Constructor completo. */
    public Parcela(Long id, String nombre, Double hectareas, TipoSuelo tipoSuelo, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.hectareas = hectareas;
        this.tipoSuelo = tipoSuelo;
        this.ubicacion = ubicacion;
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

    public Double getHectareas() {
        return hectareas;
    }

    public void setHectareas(Double hectareas) {
        this.hectareas = hectareas;
    }

    public TipoSuelo getTipoSuelo() {
        return tipoSuelo;
    }

    public void setTipoSuelo(TipoSuelo tipoSuelo) {
        this.tipoSuelo = tipoSuelo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Parcela{" +
                "id=" + id + ", " +

                "nombre=" + nombre + ", " +

                "hectareas=" + hectareas + ", " +

                "tipoSuelo=" + tipoSuelo + ", " +

                "ubicacion=" + ubicacion + "}";

    }
}
