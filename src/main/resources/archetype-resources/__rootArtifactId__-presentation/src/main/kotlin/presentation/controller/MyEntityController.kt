package ${package}.presentation.controller

import ${package}.application.usecase.CreateMyEntityUseCase
import ${package}.application.usecase.GetMyEntityUseCase
import ${package}.domain.model.MyEntityId
import ${package}.presentation.dto.CreateMyEntityRequest
import ${package}.presentation.dto.MyEntityResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.net.URI
import java.util.UUID

@RestController
@RequestMapping(MyEntityController.BASE_PATH)
class MyEntityController(
    private val createMyEntityUseCase: CreateMyEntityUseCase,
    private val getMyEntityUseCase: GetMyEntityUseCase
) {

    @PostMapping
    fun create(@RequestBody request: CreateMyEntityRequest): ResponseEntity<MyEntityResponse> {
        val created = createMyEntityUseCase.execute(CreateMyEntityUseCase.Command(request.name))
        return ResponseEntity.created(URI.create(BASE_PATH + "/" + created.id.value))
            .body(MyEntityResponse.from(created))
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): ResponseEntity<MyEntityResponse> {
        val myEntity = getMyEntityUseCase.execute(MyEntityId.of(id.toString()))
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(MyEntityResponse.from(myEntity))
    }

    companion object {
        const val BASE_PATH = "/api/my-entities"
    }
}
