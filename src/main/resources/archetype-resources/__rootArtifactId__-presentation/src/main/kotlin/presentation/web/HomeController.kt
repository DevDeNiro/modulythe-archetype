package ${package}.presentation.web

import ${package}.presentation.web.view.homePage
import ${package}.presentation.web.view.renderHtml
import org.springframework.http.MediaType
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ResponseBody

/**
 * Server-side rendered HTML with kotlinx.html (public page, see SecurityConfig).
 */
@Controller
class HomeController {

    @GetMapping("/", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun home(): String = renderHtml { homePage("${rootArtifactId}") }
}
