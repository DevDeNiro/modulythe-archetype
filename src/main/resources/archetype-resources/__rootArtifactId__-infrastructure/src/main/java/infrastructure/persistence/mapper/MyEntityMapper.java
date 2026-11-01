package ${package}.infrastructure.persistence.mapper;

import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import ${package}.infrastructure.persistence.entity.MyEntityDbo;
import com.modulythe.framework.infrastructure.mapper.JpaMapper;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MyEntityMapper implements JpaMapper<MyEntity, MyEntityDbo> {

    @Override
    public MyEntityDbo mapToEntity(MyEntity domain) {
        return new MyEntityDbo(
                UUID.fromString(domain.getId().value()),
                domain.getName(),
                // A new aggregate has a negative version: let JPA persist it.
                domain.getVersion() < 0 ? null : domain.getVersion(),
                domain.getLastModified());
    }

    @Override
    public MyEntity mapToDomain(MyEntityDbo entity) {
        return MyEntity.builder(MyEntityId.of(entity.getId().toString()))
                .name(entity.getName())
                .version(entity.getVersion())
                .lastModified(entity.getLastModified())
                .build();
    }
}
