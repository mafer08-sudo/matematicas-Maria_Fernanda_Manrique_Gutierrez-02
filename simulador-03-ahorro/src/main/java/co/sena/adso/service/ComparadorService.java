package co.sena.adso.service;

import co.sena.adso.dto.*;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ComparadorService {

    private final ProveedorService proveedorService;

    public ComparadorService(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    public ComparadorResponse comparar(ComparadorRequest request) {

        BigDecimal tasaAnual =
                request.getTasaMensual()
                        .multiply(BigDecimal.valueOf(12));

        InteresResponse simple =
                proveedorService.interesSimple(
                        new InteresRequest(
                                request.getCapital(),
                                tasaAnual,
                                request.getMeses()
                        )
                );

        InteresResponse compuesto =
                proveedorService.interesCompuesto(
                        new InteresRequest(
                                request.getCapital(),
                                request.getTasaMensual(),
                                request.getMeses()
                        )
                );

        BigDecimal diferencia =
                compuesto.getTotal()
                        .subtract(simple.getTotal());

        String mejorOpcion;

        int comparacion =
                compuesto.getTotal()
                        .compareTo(simple.getTotal());

        if (comparacion > 0) {
            mejorOpcion = "COMPUESTO";
        } else if (comparacion < 0) {
            mejorOpcion = "SIMPLE";
        } else {
            mejorOpcion = "IGUALES";
        }

        ComparadorResponse response =
                new ComparadorResponse();

        response.setTotalSimple(simple.getTotal());
        response.setTotalCompuesto(compuesto.getTotal());
        response.setDiferencia(diferencia);
        response.setMejorOpcion(mejorOpcion);

        return response;
    }
}