package com.demo.taskmanager.model;

import javax.annotation.processing.Generated;

/**
 * Clase generada automáticamente por CodeGenerator desde model/domain.xmi.
 * NO editar este archivo manualmente — modificar domain.puml y regenerar.
 *
 * @see <a href="../../../../../model/domain.puml">domain.puml</a>
 */
@Generated("CodeGenerator")
public class TipoSuelo {

    private Object ARCILLOSO;
    private Object ARENOSO;
    private Object LIMOSO;
    private Object FRANCO;

    /** Constructor por defecto requerido por el generador. */
    public TipoSuelo() {}

    /** Constructor completo. */
    public TipoSuelo(Object ARCILLOSO, Object ARENOSO, Object LIMOSO, Object FRANCO) {
        this.ARCILLOSO = ARCILLOSO;
        this.ARENOSO = ARENOSO;
        this.LIMOSO = LIMOSO;
        this.FRANCO = FRANCO;
    }

    public Object getARCILLOSO() {
        return ARCILLOSO;
    }

    public void setARCILLOSO(Object ARCILLOSO) {
        this.ARCILLOSO = ARCILLOSO;
    }

    public Object getARENOSO() {
        return ARENOSO;
    }

    public void setARENOSO(Object ARENOSO) {
        this.ARENOSO = ARENOSO;
    }

    public Object getLIMOSO() {
        return LIMOSO;
    }

    public void setLIMOSO(Object LIMOSO) {
        this.LIMOSO = LIMOSO;
    }

    public Object getFRANCO() {
        return FRANCO;
    }

    public void setFRANCO(Object FRANCO) {
        this.FRANCO = FRANCO;
    }

    @Override
    public String toString() {
        return "TipoSuelo{" +
                "ARCILLOSO=" + ARCILLOSO + ", " +

                "ARENOSO=" + ARENOSO + ", " +

                "LIMOSO=" + LIMOSO + ", " +

                "FRANCO=" + FRANCO + "}";

    }
}
