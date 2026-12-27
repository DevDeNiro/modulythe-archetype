package ${package}.infrastructure.persistence.mapper

import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import ${package}.infrastructure.persistence.entity.MyEntityDbo
import com.modulythe.framework.domain.ddd.BaseAggregateRoot
import org.springframework.stereotype.Component

@Component
class MyEntityMapper {

    fun mapToEntity(domain: MyEntity): MyEntityDbo = MyEntityDbo(
        id = domain.id.uuid,
        name = domain.name,
        // A new aggregate has a negative version: let JPA persist it.
        version = domain.version.takeIf { it >= 0 },
        lastModified = domain.lastModified
    )

    fun mapToDomain(entity: MyEntityDbo): MyEntity =
        MyEntity.Builder(MyEntityId.of(entity.id))
            .name(entity.name)
            .version(entity.version ?: BaseAggregateRoot.NEW_VERSION)
            .lastModified(entity.lastModified)
            .rehydrate()
}
