package ar.edu.utn.frba.ddsi.climalert;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        // Evita que los schedulers golpeen servicios externos durante el test de contexto.
        "climalert.schedule.collection-rate-ms=3600000",
        "climalert.schedule.evaluation-rate-ms=3600000"
})
class ClimalertServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
