package co.sena.adso.controller;

import co.sena.adso.dto.ResumenRequest;
import co.sena.adso.dto.ResumenResponse;
import co.sena.adso.dto.DesviacionReques;
import co.sena.adso.dto.DesviacionResponse;
import co.sena.adso.service.EstadisticaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estadistica")
public class EstadisticaController {

    private final EstadisticaService estadisticaService;

    public EstadisticaController(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @PostMapping("/resumen")
    public ResponseEntity<ResumenResponse> resumen(
            @RequestBody ResumenRequest request) {
        return ResponseEntity.ok(
                estadisticaService.resumen(request)
        );
    }

    @PostMapping("/desviacion")
    public ResponseEntity<DesviacionResponse> desviacion(
            @RequestBody DesviacionReques request) {
        return ResponseEntity.ok(
                estadisticaService.desviacion(request)
        );
    }
}