package ${package}

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.postgresql.PostgreSQLContainer
import java.util.UUID

/**
 * End-to-end tests against a real PostgreSQL (Testcontainers). Skipped when Docker is not available.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class ApplicationIT {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun `health is public`() {
        mockMvc.get("/actuator/health").andExpect { status { isOk() } }
    }

    @Test
    fun `api requires authentication`() {
        mockMvc.get("/api/my-entities/{id}", UUID.randomUUID()).andExpect { status { isUnauthorized() } }
    }

    @Test
    fun `creates then reads an entity`() {
        val location = mockMvc.post("/api/my-entities") {
            with(jwt())
            contentType = MediaType.APPLICATION_JSON
            content = """{"name": "First"}"""
        }.andExpect {
            status { isCreated() }
            header { exists("Location") }
            jsonPath("$.name") { value("First") }
        }.andReturn().response.getHeader("Location")!!

        mockMvc.get(location) { with(jwt()) }.andExpect {
            status { isOk() }
            jsonPath("$.name") { value("First") }
        }
    }

    @Test
    fun `unknown entity returns 404`() {
        mockMvc.get("/api/my-entities/{id}", UUID.randomUUID()) { with(jwt()) }
            .andExpect { status { isNotFound() } }
    }

    @Test
    fun `invalid name returns 400 with the business error code`() {
        mockMvc.post("/api/my-entities") {
            with(jwt())
            contentType = MediaType.APPLICATION_JSON
            content = """{"name": " "}"""
        }.andExpect {
            status { isBadRequest() }
            content { contentType(MediaType.APPLICATION_PROBLEM_JSON) }
            jsonPath("$.errors[0].code") { value("MY_ENTITY_NAME_BLANK") }
        }
    }

    @Test
    fun `home page is public html`() {
        mockMvc.get("/").andExpect {
            status { isOk() }
            content { contentTypeCompatibleWith(MediaType.TEXT_HTML) }
        }
    }

    companion object {
        @Container
        @ServiceConnection
        @JvmStatic
        val postgres = PostgreSQLContainer("postgres:17-alpine")
    }
}
