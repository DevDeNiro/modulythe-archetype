package ${package}.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Beans expected by modulythe-core but not provided by Spring Boot.
 */
@Configuration
public class ModulytheConfig {

    /**
     * Used by modulythe-core's {@code ServletTechnicalRestClient}.
     */
    @Bean
    RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
