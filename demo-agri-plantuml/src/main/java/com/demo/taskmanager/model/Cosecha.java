package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Cosecha {

    private Long id;
    private String fecha;
    private Double cantidadKg;
    private String calidad;
    private String observaciones;

    /** Constructor por defecto requerido por el generador. */
    public Cosecha() {}

    /** Constructor completo. */
    public Cosecha(Long id, String fecha, Double cantidadKg, String calidad, String observaciones) {
        this.id = id;
        this.fecha = fecha;
        this.cantidadKg = cantidadKg;
        this.calidad = calidad;
        this.observaciones = observaciones;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Double getCantidadKg() {
        return cantidadKg;
    }

    public void setCantidadKg(Double cantidadKg) {
        this.cantidadKg = cantidadKg;
    }

    public String getCalidad() {
        return calidad;
    }

    public void setCalidad(String calidad) {
        this.calidad = calidad;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Cosecha{" +
                "id=" + id + ", " +

                "fecha=" + fecha + ", " +

                "cantidadKg=" + cantidadKg + ", " +

                "calidad=" + calidad + ", " +

                "observaciones=" + observaciones + "}";

    }
}
