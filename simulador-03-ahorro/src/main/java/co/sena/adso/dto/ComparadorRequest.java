package co.sena.adso.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ComparadorRequest {

    @NotNull
    private BigDecimal capital;

    @NotNull
    private BigDecimal tasaMensual;

    @NotNull
    private Integer meses;

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public BigDecimal getTasaMensual() {
        return tasaMensual;
    }

    public void setTasaMensual(BigDecimal tasaMensual) {
        this.tasaMensual = tasaMensual;
    }

    public Integer getMeses() {
        return meses;
    }

    public void setMeses(Integer meses) {
        this.meses = meses;
    }
}