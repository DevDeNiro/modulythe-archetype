package ${package}.presentation.dto;

import ${package}.domain.model.MyEntity;

public record MyEntityResponse(String id, String name) {

    public static MyEntityResponse from(MyEntity myEntity) {
        return new MyEntityResponse(myEntity.getId().value(), myEntity.getName());
    }
}
