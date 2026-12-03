
package co.sena.adso.dto;

import java.math.BigDecimal;

public class DesviacionResponse {

    private BigDecimal varianza;
    private BigDecimal desviacion;

    public DesviacionResponse() {
    }

    public DesviacionResponse(BigDecimal varianza, BigDecimal desviacion) {
        this.varianza = varianza;
        this.desviacion = desviacion;
    }

    public BigDecimal getVarianza() {
        return varianza;
    }

    public void setVarianza(BigDecimal varianza) {
        this.varianza = varianza;
    }

    public BigDecimal getDesviacion() {
        return desviacion;
    }

    public void setDesviacion(BigDecimal desviacion) {
        this.desviacion = desviacion;
    }
}
