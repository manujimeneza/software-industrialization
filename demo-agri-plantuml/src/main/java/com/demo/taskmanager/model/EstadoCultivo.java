package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class EstadoCultivo {

    private Object SEMBRADO;
    private Object EN_CRECIMIENTO;
    private Object LISTO_PARA_COSECHAR;
    private Object COSECHADO;

    /** Constructor por defecto requerido por el generador. */
    public EstadoCultivo() {}

    /** Constructor completo. */
    public EstadoCultivo(Object SEMBRADO, Object EN_CRECIMIENTO, Object LISTO_PARA_COSECHAR, Object COSECHADO) {
        this.SEMBRADO = SEMBRADO;
        this.EN_CRECIMIENTO = EN_CRECIMIENTO;
        this.LISTO_PARA_COSECHAR = LISTO_PARA_COSECHAR;
        this.COSECHADO = COSECHADO;
    }

    public Object getSEMBRADO() {
        return SEMBRADO;
    }

    public void setSEMBRADO(Object SEMBRADO) {
        this.SEMBRADO = SEMBRADO;
    }

    public Object getEN_CRECIMIENTO() {
        return EN_CRECIMIENTO;
    }

    public void setEN_CRECIMIENTO(Object EN_CRECIMIENTO) {
        this.EN_CRECIMIENTO = EN_CRECIMIENTO;
    }

    public Object getLISTO_PARA_COSECHAR() {
        return LISTO_PARA_COSECHAR;
    }

    public void setLISTO_PARA_COSECHAR(Object LISTO_PARA_COSECHAR) {
        this.LISTO_PARA_COSECHAR = LISTO_PARA_COSECHAR;
    }

    public Object getCOSECHADO() {
        return COSECHADO;
    }

    public void setCOSECHADO(Object COSECHADO) {
        this.COSECHADO = COSECHADO;
    }

    @Override
    public String toString() {
        return "EstadoCultivo{" +
                "SEMBRADO=" + SEMBRADO + ", " +

                "EN_CRECIMIENTO=" + EN_CRECIMIENTO + ", " +

                "LISTO_PARA_COSECHAR=" + LISTO_PARA_COSECHAR + ", " +

                "COSECHADO=" + COSECHADO + "}";

    }
}
