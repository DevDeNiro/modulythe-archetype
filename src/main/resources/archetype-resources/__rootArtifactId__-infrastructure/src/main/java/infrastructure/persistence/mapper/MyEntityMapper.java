package ${package}.infrastructure.persistence.mapper;

import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import ${package}.infrastructure.persistence.entity.MyEntityDbo;
import org.springframework.stereotype.Component;

@Component
public class MyEntityMapper {

    public MyEntityDbo mapToEntity(MyEntity domain) {
        return new MyEntityDbo(
                domain.getId().uuid(),
                domain.getName(),
                // A new aggregate has a negative version: let JPA persist it.
                domain.getVersion() < 0 ? null : domain.getVersion(),
                domain.getLastModified());
    }

    public MyEntity mapToDomain(MyEntityDbo entity) {
        return MyEntity.builder(MyEntityId.of(entity.getId()))
                .name(entity.getName())
                .version(entity.getVersion())
                .lastModified(entity.getLastModified())
                .rehydrate();
    }
}
