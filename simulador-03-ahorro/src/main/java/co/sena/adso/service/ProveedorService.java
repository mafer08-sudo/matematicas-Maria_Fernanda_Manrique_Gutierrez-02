
package co.sena.adso.service;

import co.sena.adso.dto.InteresRequest;
import co.sena.adso.dto.InteresResponse;
import co.sena.adso.exception.DatosRechazadosException;
import co.sena.adso.exception.ProveedorNoDisponibleException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.*;

@Service
public class ProveedorService {

    private final RestTemplate restTemplate;

    @Value("${proveedor.url}")
    private String proveedorUrl;

    public ProveedorService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public InteresResponse interesSimple(InteresRequest request) {
        return consumirProveedor("/api/interes/simple", request);
    }

    public InteresResponse interesCompuesto(InteresRequest request) {
        return consumirProveedor("/api/interes/compuesto", request);
    }

    private InteresResponse consumirProveedor(
            String endpoint,
            InteresRequest request) {

        try {
            ResponseEntity<InteresResponse> response =
                    restTemplate.postForEntity(
                            proveedorUrl + endpoint,
                            request,
                            InteresResponse.class
                    );

            return response.getBody();

        } catch (HttpClientErrorException.BadRequest e) {

            throw new DatosRechazadosException(
                    obtenerMensaje(e.getResponseBodyAsString())
            );

        } catch (RestClientException e) {

            throw new ProveedorNoDisponibleException(
                    "Proveedor no disponible"
            );
        }
    }

    private String obtenerMensaje(String cuerpo) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper()
                    .readTree(cuerpo)
                    .path("mensaje")
                    .asText("El proveedor rechazó los datos");
        } catch (Exception e) {
            return "El proveedor rechazó los datos";
        }
    }
}
