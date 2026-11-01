package ${package};

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point.
 * <p>
 * modulythe-core components ({@code com.modulythe.framework}) are registered through component scanning.
 * The application package comes first so that its beans (e.g. the security filter chain) take precedence over
 * the defaults shipped by modulythe-core.
 */
@SpringBootApplication(scanBasePackages = {"${package}", "com.modulythe.framework"})
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
