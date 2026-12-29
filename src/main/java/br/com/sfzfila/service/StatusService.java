package br.com.sfzfila.service;

import br.com.sfzfila.dto.StatusResponse;
import org.springframework.stereotype.Service;

@Service
public class StatusService {

    public StatusResponse getStatus() {
        return new StatusResponse("UP", "sfz-fila");
    }
}
