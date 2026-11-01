package ${package}.presentation.web.view

import kotlinx.html.HTML
import kotlinx.html.html
import kotlinx.html.stream.createHTML

/**
 * Renders a full HTML document with the kotlinx.html DSL.
 */
fun renderHtml(block: HTML.() -> Unit): String =
    "<!DOCTYPE html>" + createHTML(prettyPrint = false).html(block = block)
