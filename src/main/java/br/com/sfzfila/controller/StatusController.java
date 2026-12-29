package br.com.sfzfila.controller;

import br.com.sfzfila.dto.StatusResponse;
import br.com.sfzfila.service.StatusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/status")
public class StatusController {

    private final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping
    public StatusResponse getStatus() {
        return statusService.getStatus();
    }
}
