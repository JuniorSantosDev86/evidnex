package br.com.evidnex.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final String environment;

    public HealthController(@Value("${app.environment:local}") String environment) {
        this.environment = environment;
    }

    @GetMapping
    public HealthResponse health() {
        return new HealthResponse("UP", "evidnex-backend", environment);
    }
}
