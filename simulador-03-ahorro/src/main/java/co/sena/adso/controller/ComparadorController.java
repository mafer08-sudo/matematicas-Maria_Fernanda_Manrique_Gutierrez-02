
package co.sena.adso.controller;

import co.sena.adso.dto.ComparadorRequest;
import co.sena.adso.dto.ComparadorResponse;
import co.sena.adso.service.ComparadorService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulador")
public class ComparadorController {

    private final ComparadorService comparadorService;

    public ComparadorController(ComparadorService comparadorService) {
        this.comparadorService = comparadorService;
    }

    @PostMapping("/ahorro")
    public ComparadorResponse comparar(
            @Valid @RequestBody ComparadorRequest request) {

        return comparadorService.comparar(request);
    }
}
