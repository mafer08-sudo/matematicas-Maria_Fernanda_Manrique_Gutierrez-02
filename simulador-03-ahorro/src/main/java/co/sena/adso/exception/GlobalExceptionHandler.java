package co.sena.adso.exception;

import co.sena.adso.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse solicitudMalFormada() {
        return new ErrorResponse(
                "SOLICITUD_INVALIDA",
                "La solicitud es inválida"
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse solicitudInvalida() {
        return new ErrorResponse(
                "SOLICITUD_INVALIDA",
                "La solicitud es inválida"
        );
    }

    @ExceptionHandler(DatosRechazadosException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErrorResponse datosRechazados(
            DatosRechazadosException e) {

        return new ErrorResponse(
                "DATOS_RECHAZADOS",
                e.getMessage()
        );
    }

    @ExceptionHandler(ProveedorNoDisponibleException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ErrorResponse proveedorNoDisponible(
            ProveedorNoDisponibleException e) {

        return new ErrorResponse(
                "PROVEEDOR_NO_DISPONIBLE",
                e.getMessage()
        );
    }

}