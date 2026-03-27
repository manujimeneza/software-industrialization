package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class Diagnostico {

    private Long id;
    private String nombre;
    private String version;
    private String conclusion;
    private String causaRaiz;
    private String recomendacion;

    /** Constructor por defecto requerido por el generador. */
    public Diagnostico() {}

    /** Constructor completo. */
    public Diagnostico(Long id, String nombre, String version, String conclusion, String causaRaiz, String recomendacion) {
        this.id = id;
        this.nombre = nombre;
        this.version = version;
        this.conclusion = conclusion;
        this.causaRaiz = causaRaiz;
        this.recomendacion = recomendacion;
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

    public String getConclusion() {
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public String getCausaRaiz() {
        return causaRaiz;
    }

    public void setCausaRaiz(String causaRaiz) {
        this.causaRaiz = causaRaiz;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public void setRecomendacion(String recomendacion) {
        this.recomendacion = recomendacion;
    }

    @Override
    public String toString() {
        return "Diagnostico{" +
                "id=" + id + ", " +

                "nombre=" + nombre + ", " +

                "version=" + version + ", " +

                "conclusion=" + conclusion + ", " +

                "causaRaiz=" + causaRaiz + ", " +

                "recomendacion=" + recomendacion + "}";

    }
}
