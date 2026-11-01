package ${package}.presentation.web.view

import kotlinx.html.*

/**
 * Sample page written with the kotlinx.html DSL.
 */
fun HTML.homePage(applicationName: String) {
    lang = "en"
    head {
        meta(charset = "utf-8")
        meta(name = "viewport", content = "width=device-width, initial-scale=1")
        title(applicationName)
    }
    body {
        main {
            h1 { +applicationName }
            p { +"Hexagonal Spring Boot application built on modulythe-core." }
            ul {
                li { a(href = "/swagger-ui.html") { +"API documentation (Swagger UI)" } }
                li { a(href = "/actuator/health") { +"Health" } }
            }
        }
    }
}
