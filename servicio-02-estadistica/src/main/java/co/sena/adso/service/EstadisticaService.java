
package co.sena.adso.service;

import co.sena.adso.dto.ResumenRequest;
import co.sena.adso.dto.ResumenResponse;
import co.sena.adso.dto.DesviacionReques;
import co.sena.adso.dto.DesviacionResponse;
import co.sena.adso.exception.EstadisticaException;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

@Service
public class EstadisticaService {

    public ResumenResponse resumen(ResumenRequest request) {

        if (request == null || request.getValores() == null) {
            throw new EstadisticaException(
                    "SOLICITUD_INVALIDA",
                    "La solicitud es inválida"
            );
        }

        List<BigDecimal> valores = request.getValores();

        if (valores.isEmpty()) {
            throw new EstadisticaException(
                    "LISTA_VACIA",
                    "La lista de valores está vacía"
            );
        }

        if (valores.size() > 1000) {
            throw new EstadisticaException(
                    "DEMASIADOS_VALORES",
                    "La lista supera el máximo permitido"
            );
        }

        int cantidad = valores.size();

        BigDecimal suma = BigDecimal.ZERO;

        for (BigDecimal valor : valores) {
            suma = suma.add(valor);
        }

        BigDecimal media = suma.divide(
                BigDecimal.valueOf(cantidad),
                2,
                RoundingMode.HALF_UP
        );

        List<BigDecimal> ordenados = valores.stream()
                .sorted(Comparator.naturalOrder())
                .toList();

        BigDecimal mediana;

        if (cantidad % 2 == 0) {
            BigDecimal valor1 = ordenados.get((cantidad / 2) - 1);
            BigDecimal valor2 = ordenados.get(cantidad / 2);

            mediana = valor1.add(valor2)
                    .divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);

        } else {
            mediana = ordenados.get(cantidad / 2)
                    .setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal minimo = ordenados.get(0);
        BigDecimal maximo = ordenados.get(cantidad - 1);

        return new ResumenResponse(
                cantidad,
                media,
                mediana,
                minimo,
                maximo
        );
    }

    public DesviacionResponse desviacion(DesviacionReques request) {

        if (request == null || request.getValores() == null
                || request.getTipo() == null) {
            throw new EstadisticaException(
                    "SOLICITUD_INVALIDA",
                    "La solicitud es inválida"
            );
        }

        List<BigDecimal> valores = request.getValores();

        if (valores.isEmpty()) {
            throw new EstadisticaException(
                    "LISTA_VACIA",
                    "La lista de valores está vacía"
            );
        }

        if (valores.size() > 1000) {
            throw new EstadisticaException(
                    "DEMASIADOS_VALORES",
                    "La lista supera el máximo permitido"
            );
        }

        String tipo = request.getTipo();

        if (!tipo.equals("POBLACIONAL") && !tipo.equals("MUESTRAL")) {
            throw new EstadisticaException(
                    "TIPO_INVALIDO",
                    "El tipo debe ser POBLACIONAL o MUESTRAL"
            );
        }

        int cantidad = valores.size();

        if (tipo.equals("MUESTRAL") && cantidad < 2) {
            throw new EstadisticaException(
                    "DATOS_INSUFICIENTES",
                    "Se necesitan al menos dos valores para el cálculo muestral"
            );
        }

        BigDecimal suma = BigDecimal.ZERO;

        for (BigDecimal valor : valores) {
            suma = suma.add(valor);
        }

        BigDecimal media = suma.divide(
                BigDecimal.valueOf(cantidad),
                20,
                RoundingMode.HALF_UP
        );

        BigDecimal sumaCuadrados = BigDecimal.ZERO;

        for (BigDecimal valor : valores) {
            BigDecimal diferencia = valor.subtract(media);
            sumaCuadrados = sumaCuadrados.add(
                    diferencia.multiply(diferencia)
            );
        }

        int divisor = tipo.equals("POBLACIONAL")
                ? cantidad
                : cantidad - 1;

        BigDecimal varianzaSinRedondear = sumaCuadrados.divide(
                BigDecimal.valueOf(divisor),
                20,
                RoundingMode.HALF_UP
        );

        BigDecimal desviacionSinRedondear = varianzaSinRedondear.sqrt(
                new java.math.MathContext(20, java.math.RoundingMode.HALF_UP)
        );

        BigDecimal varianza = varianzaSinRedondear.setScale(
                4,
                RoundingMode.HALF_UP
        );

        BigDecimal desviacion = desviacionSinRedondear.setScale(
                4,
                RoundingMode.HALF_UP
        );

        return new DesviacionResponse(varianza, desviacion);
    }
}
