package co.sena.adso.exception;

public class EstadisticaException extends RuntimeException {

    private final String codigo;

    public EstadisticaException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}