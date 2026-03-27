package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Reporte {

    private Long id;
    private String titulo;
    private String fechaGeneracion;
    private String formato;
    private String descripcion;
    private String urlArchivo;
    private Long tamanoKb;
    private EstadoReporte estado;

    /** Constructor por defecto requerido por el generador. */
    public Reporte() {}

    /** Constructor completo. */
    public Reporte(Long id, String titulo, String fechaGeneracion, String formato, String descripcion, String urlArchivo, Long tamanoKb, EstadoReporte estado) {
        this.id = id;
        this.titulo = titulo;
        this.fechaGeneracion = fechaGeneracion;
        this.formato = formato;
        this.descripcion = descripcion;
        this.urlArchivo = urlArchivo;
        this.tamanoKb = tamanoKb;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }

    public Long getTamanoKb() {
        return tamanoKb;
    }

    public void setTamanoKb(Long tamanoKb) {
        this.tamanoKb = tamanoKb;
    }

    public EstadoReporte getEstado() {
        return estado;
    }

    public void setEstado(EstadoReporte estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Reporte{" +
                "id=" + id + ", " +

                "titulo=" + titulo + ", " +

                "fechaGeneracion=" + fechaGeneracion + ", " +

                "formato=" + formato + ", " +

                "descripcion=" + descripcion + ", " +

                "urlArchivo=" + urlArchivo + ", " +

                "tamanoKb=" + tamanoKb + ", " +

                "estado=" + estado + "}";

    }
}
