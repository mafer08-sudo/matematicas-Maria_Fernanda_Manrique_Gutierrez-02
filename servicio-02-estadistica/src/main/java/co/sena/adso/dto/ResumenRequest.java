package co.sena.adso.dto;

import java.math.BigDecimal;
import java.util.List;

public class ResumenRequest {

    private List<BigDecimal> valores;

    public List<BigDecimal> getValores() {
        return valores;
    }

    public void setValores(List<BigDecimal> valores) {
        this.valores = valores;
    }
}