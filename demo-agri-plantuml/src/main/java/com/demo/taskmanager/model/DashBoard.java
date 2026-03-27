package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class DashBoard {

    private Long id;
    private String titulo;
    private String fechaGeneracion;
    private String urlVisualizacion;
    private String indicadores;
    private String periodo;

    /** Constructor por defecto requerido por el generador. */
    public DashBoard() {}

    /** Constructor completo. */
    public DashBoard(Long id, String titulo, String fechaGeneracion, String urlVisualizacion, String indicadores, String periodo) {
        this.id = id;
        this.titulo = titulo;
        this.fechaGeneracion = fechaGeneracion;
        this.urlVisualizacion = urlVisualizacion;
        this.indicadores = indicadores;
        this.periodo = periodo;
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

    public String getUrlVisualizacion() {
        return urlVisualizacion;
    }

    public void setUrlVisualizacion(String urlVisualizacion) {
        this.urlVisualizacion = urlVisualizacion;
    }

    public String getIndicadores() {
        return indicadores;
    }

    public void setIndicadores(String indicadores) {
        this.indicadores = indicadores;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    @Override
    public String toString() {
        return "DashBoard{" +
                "id=" + id + ", " +

                "titulo=" + titulo + ", " +

                "fechaGeneracion=" + fechaGeneracion + ", " +

                "urlVisualizacion=" + urlVisualizacion + ", " +

                "indicadores=" + indicadores + ", " +

                "periodo=" + periodo + "}";

    }
}
