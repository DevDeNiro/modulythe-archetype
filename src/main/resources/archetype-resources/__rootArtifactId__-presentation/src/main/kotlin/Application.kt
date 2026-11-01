package ${package}

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * Application entry point.
 *
 * modulythe-core components (`com.modulythe.framework`) are registered through component scanning.
 * The application package comes first so that its beans (e.g. the security filter chain) take precedence over
 * the defaults shipped by modulythe-core.
 */
@SpringBootApplication(scanBasePackages = ["${package}", "com.modulythe.framework"])
class Application

fun main(args: Array<String>) {
    runApplication<Application>(*args)
}
