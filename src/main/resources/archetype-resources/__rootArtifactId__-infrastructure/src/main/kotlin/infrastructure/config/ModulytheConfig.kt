package ${package}.infrastructure.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestTemplate

/**
 * Beans expected by modulythe-core but not provided by Spring Boot.
 */
@Configuration
class ModulytheConfig {

    /**
     * Used by modulythe-core's `ServletTechnicalRestClient`.
     */
    @Bean
    fun restTemplate(): RestTemplate = RestTemplate()
}
