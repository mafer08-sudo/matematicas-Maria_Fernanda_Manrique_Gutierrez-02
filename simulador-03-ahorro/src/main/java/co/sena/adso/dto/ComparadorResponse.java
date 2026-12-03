package co.sena.adso.dto;

import java.math.BigDecimal;

public class ComparadorResponse {

    private BigDecimal totalSimple;
    private BigDecimal totalCompuesto;
    private BigDecimal diferencia;
    private String mejorOpcion;

    public BigDecimal getTotalSimple() {
        return totalSimple;
    }

    public void setTotalSimple(BigDecimal totalSimple) {
        this.totalSimple = totalSimple;
    }

    public BigDecimal getTotalCompuesto() {
        return totalCompuesto;
    }

    public void setTotalCompuesto(BigDecimal totalCompuesto) {
        this.totalCompuesto = totalCompuesto;
    }

    public BigDecimal getDiferencia() {
        return diferencia;
    }

    public void setDiferencia(BigDecimal diferencia) {
        this.diferencia = diferencia;
    }

    public String getMejorOpcion() {
        return mejorOpcion;
    }

    public void setMejorOpcion(String mejorOpcion) {
        this.mejorOpcion = mejorOpcion;
    }
}