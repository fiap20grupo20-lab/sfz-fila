package br.com.sfzfila.controller;

import br.com.sfzfila.dto.StatusResponse;
import br.com.sfzfila.service.StatusService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final StatusService statusService;

    public HealthController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping("/health")
    @Operation(summary = "Verifica se o servidor está disponível")
    public StatusResponse getHealth() {
        return statusService.getStatus();
    }
}
