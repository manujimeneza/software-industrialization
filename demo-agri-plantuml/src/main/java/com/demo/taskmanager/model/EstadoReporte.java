package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class EstadoReporte {

    private Object PENDIENTE;
    private Object GENERADO;
    private Object PUBLICADO;

    /** Constructor por defecto requerido por el generador. */
    public EstadoReporte() {}

    /** Constructor completo. */
    public EstadoReporte(Object PENDIENTE, Object GENERADO, Object PUBLICADO) {
        this.PENDIENTE = PENDIENTE;
        this.GENERADO = GENERADO;
        this.PUBLICADO = PUBLICADO;
    }

    public Object getPENDIENTE() {
        return PENDIENTE;
    }

    public void setPENDIENTE(Object PENDIENTE) {
        this.PENDIENTE = PENDIENTE;
    }

    public Object getGENERADO() {
        return GENERADO;
    }

    public void setGENERADO(Object GENERADO) {
        this.GENERADO = GENERADO;
    }

    public Object getPUBLICADO() {
        return PUBLICADO;
    }

    public void setPUBLICADO(Object PUBLICADO) {
        this.PUBLICADO = PUBLICADO;
    }

    @Override
    public String toString() {
        return "EstadoReporte{" +
                "PENDIENTE=" + PENDIENTE + ", " +

                "GENERADO=" + GENERADO + ", " +

                "PUBLICADO=" + PUBLICADO + "}";

    }
}
