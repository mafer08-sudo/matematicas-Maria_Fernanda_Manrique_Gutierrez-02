package co.sena.adso.dto;

import java.math.BigDecimal;

public class InteresRequest {

    private BigDecimal capital;
    private BigDecimal tasa;
    private Integer tiempo;

    public InteresRequest() {
    }

    public InteresRequest(BigDecimal capital,
                          BigDecimal tasa,
                          Integer tiempo) {
        this.capital = capital;
        this.tasa = tasa;
        this.tiempo = tiempo;
    }

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public Integer getTiempo() {
        return tiempo;
    }

    public void setTiempo(Integer tiempo) {
        this.tiempo = tiempo;
    }
}