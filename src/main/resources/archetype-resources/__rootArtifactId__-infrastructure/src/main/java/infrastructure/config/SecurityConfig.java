package ${package}.infrastructure.config;

import com.modulythe.framework.application.security.AuthenticatedUser;
import com.modulythe.framework.application.security.UserMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Locale;

/**
 * Stateless OAuth2 resource server (JWT): everything is authenticated except {@code PUBLIC_PATHS}.
 * <p>
 * This chain replaces the default one shipped by modulythe-core (the application package is scanned first,
 * see {@code Application}), while method security and {@code modulythe.security.*} validation stay active.
 */
@Configuration
public class SecurityConfig {

    private static final String[] PUBLIC_PATHS = {
            "/actuator/health/**",
            "/actuator/info",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, UserMapper userMapper) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_PATHS).permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(token -> toAuthentication(token, userMapper))))
                .build();
    }

    /**
     * Exposes modulythe's {@link AuthenticatedUser} as principal, with {@code ROLE_*} authorities.
     */
    private static AbstractAuthenticationToken toAuthentication(Jwt jwt, UserMapper userMapper) {
        AuthenticatedUser user = userMapper.toAuthenticatedUser(jwt.getClaims());
        var authorities = user.roles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase(Locale.ROOT)))
                .toList();
        return new UsernamePasswordAuthenticationToken(user, jwt, authorities);
    }
}
