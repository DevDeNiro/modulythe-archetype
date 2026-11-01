package ${package}.infrastructure.config

import com.modulythe.framework.application.security.AuthenticatedUser
import com.modulythe.framework.application.security.UserMapper
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AbstractAuthenticationToken
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.web.SecurityFilterChain

/**
 * Stateless OAuth2 resource server (JWT): everything is authenticated except [PUBLIC_PATHS].
 *
 * This chain replaces the default one shipped by modulythe-core (the application package is scanned first,
 * see `Application`), while method security and `modulythe.security.*` validation stay active.
 */
@Configuration
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity, userMapper: UserMapper): SecurityFilterChain = http
        .csrf { it.disable() }
        .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
        .authorizeHttpRequests {
            it.requestMatchers(*PUBLIC_PATHS).permitAll()
                .anyRequest().authenticated()
        }
        .oauth2ResourceServer { oauth2 ->
            oauth2.jwt { jwt -> jwt.jwtAuthenticationConverter { token -> toAuthentication(token, userMapper) } }
        }
        .build()

    /**
     * Exposes modulythe's [AuthenticatedUser] as principal, with `ROLE_*` authorities.
     */
    private fun toAuthentication(jwt: Jwt, userMapper: UserMapper): AbstractAuthenticationToken {
        val user: AuthenticatedUser = userMapper.toAuthenticatedUser(jwt.claims)
        val authorities = user.roles.map { SimpleGrantedAuthority("ROLE_" + it.uppercase()) }
        return UsernamePasswordAuthenticationToken(user, jwt, authorities)
    }

    companion object {
        private val PUBLIC_PATHS = arrayOf(
            "/",
            "/actuator/health/**",
            "/actuator/info",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html"
        )
    }
}
