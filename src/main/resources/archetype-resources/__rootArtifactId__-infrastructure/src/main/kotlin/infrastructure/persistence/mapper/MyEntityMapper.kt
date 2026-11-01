package ${package}.infrastructure.persistence.mapper

import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import ${package}.infrastructure.persistence.entity.MyEntityDbo
import com.modulythe.framework.infrastructure.mapper.JpaMapper
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class MyEntityMapper : JpaMapper<MyEntity, MyEntityDbo> {

    override fun mapToEntity(domain: MyEntity): MyEntityDbo = MyEntityDbo(
        id = UUID.fromString(domain.id.value),
        name = domain.name,
        // A new aggregate has a negative version: let JPA persist it.
        version = domain.version.takeIf { it >= 0 },
        lastModified = domain.lastModified
    )

    override fun mapToDomain(entity: MyEntityDbo): MyEntity =
        MyEntity.Builder(MyEntityId.of(entity.id.toString()))
            .name(entity.name)
            .version(entity.version ?: -1)
            .lastModified(entity.lastModified)
            .build()
}
