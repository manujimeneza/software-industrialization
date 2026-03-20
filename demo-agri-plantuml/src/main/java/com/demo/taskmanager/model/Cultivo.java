package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Cultivo {

    private Long id;
    private String nombre;
    private String variedad;
    private String fechaSiembra;
    private String fechaCosecha;
    private EstadoCultivo estado;
    private Double temperaturaIdeal;

    /** Constructor por defecto requerido por el generador. */
    public Cultivo() {}

    /** Constructor completo. */
    public Cultivo(Long id, String nombre, String variedad, String fechaSiembra, String fechaCosecha, EstadoCultivo estado, Double temperaturaIdeal) {
        this.id = id;
        this.nombre = nombre;
        this.variedad = variedad;
        this.fechaSiembra = fechaSiembra;
        this.fechaCosecha = fechaCosecha;
        this.estado = estado;
        this.temperaturaIdeal = temperaturaIdeal;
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

    public String getVariedad() {
        return variedad;
    }

    public void setVariedad(String variedad) {
        this.variedad = variedad;
    }

    public String getFechaSiembra() {
        return fechaSiembra;
    }

    public void setFechaSiembra(String fechaSiembra) {
        this.fechaSiembra = fechaSiembra;
    }

    public String getFechaCosecha() {
        return fechaCosecha;
    }

    public void setFechaCosecha(String fechaCosecha) {
        this.fechaCosecha = fechaCosecha;
    }

    public EstadoCultivo getEstado() {
        return estado;
    }

    public void setEstado(EstadoCultivo estado) {
        this.estado = estado;
    }

    public Double getTemperaturaIdeal() {
        return temperaturaIdeal;
    }

    public void setTemperaturaIdeal(Double temperaturaIdeal) {
        this.temperaturaIdeal = temperaturaIdeal;
    }

    @Override
    public String toString() {
        return "Cultivo{" +
                "id=" + id + ", " +

                "nombre=" + nombre + ", " +

                "variedad=" + variedad + ", " +

                "fechaSiembra=" + fechaSiembra + ", " +

                "fechaCosecha=" + fechaCosecha + ", " +

                "estado=" + estado + ", " +

                "temperaturaIdeal=" + temperaturaIdeal + "}";

    }
}
