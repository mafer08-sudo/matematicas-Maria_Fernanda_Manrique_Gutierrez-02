package co.sena.adso.dto;

import java.math.BigDecimal;

public class ResumenResponse {

    private Integer cantidad;
    private BigDecimal media;
    private BigDecimal mediana;
    private BigDecimal minimo;
    private BigDecimal maximo;

    public ResumenResponse() {
    }

    public ResumenResponse(Integer cantidad, BigDecimal media,
                           BigDecimal mediana, BigDecimal minimo,
                           BigDecimal maximo) {
        this.cantidad = cantidad;
        this.media = media;
        this.mediana = mediana;
        this.minimo = minimo;
        this.maximo = maximo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getMedia() {
        return media;
    }

    public void setMedia(BigDecimal media) {
        this.media = media;
    }

    public BigDecimal getMediana() {
        return mediana;
    }

    public void setMediana(BigDecimal mediana) {
        this.mediana = mediana;
    }

    public BigDecimal getMinimo() {
        return minimo;
    }

    public void setMinimo(BigDecimal minimo) {
        this.minimo = minimo;
    }

    public BigDecimal getMaximo() {
        return maximo;
    }

    public void setMaximo(BigDecimal maximo) {
        this.maximo = maximo;
    }
}