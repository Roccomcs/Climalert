package ar.edu.utn.frba.ddsi.climalert.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String healthCheck() {
        return "Hola desde el servicio de Climalert.";
    }
}
