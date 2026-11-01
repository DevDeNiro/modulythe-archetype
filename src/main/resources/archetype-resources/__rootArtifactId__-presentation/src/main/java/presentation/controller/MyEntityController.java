package ${package}.presentation.controller;

import ${package}.application.usecase.CreateMyEntityUseCase;
import ${package}.application.usecase.GetMyEntityUseCase;
import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import ${package}.presentation.dto.CreateMyEntityRequest;
import ${package}.presentation.dto.MyEntityResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(MyEntityController.BASE_PATH)
public class MyEntityController {

    static final String BASE_PATH = "/api/my-entities";

    private final CreateMyEntityUseCase createMyEntityUseCase;
    private final GetMyEntityUseCase getMyEntityUseCase;

    public MyEntityController(CreateMyEntityUseCase createMyEntityUseCase, GetMyEntityUseCase getMyEntityUseCase) {
        this.createMyEntityUseCase = createMyEntityUseCase;
        this.getMyEntityUseCase = getMyEntityUseCase;
    }

    @PostMapping
    public ResponseEntity<MyEntityResponse> create(@RequestBody CreateMyEntityRequest request) {
        MyEntity created = createMyEntityUseCase.execute(new CreateMyEntityUseCase.Command(request.name()));
        return ResponseEntity.created(URI.create(BASE_PATH + "/" + created.getId().value()))
                .body(MyEntityResponse.from(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MyEntityResponse> get(@PathVariable UUID id) {
        return ResponseEntity.of(getMyEntityUseCase.execute(MyEntityId.of(id.toString())).map(MyEntityResponse::from));
    }
}
