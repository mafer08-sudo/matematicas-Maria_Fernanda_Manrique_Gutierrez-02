
package co.sena.adso.dto;

import java.math.BigDecimal;
import java.util.List;

public class DesviacionReques {

    private List<BigDecimal> valores;
    private String tipo;

    public List<BigDecimal> getValores() {
        return valores;
    }

    public void setValores(List<BigDecimal> valores) {
        this.valores = valores;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
