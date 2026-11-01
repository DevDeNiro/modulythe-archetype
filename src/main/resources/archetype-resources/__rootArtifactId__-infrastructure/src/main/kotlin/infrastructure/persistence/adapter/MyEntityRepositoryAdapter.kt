package ${package}.infrastructure.persistence.adapter

import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import ${package}.domain.port.MyEntityRepositoryPort
import ${package}.infrastructure.persistence.mapper.MyEntityMapper
import ${package}.infrastructure.persistence.repository.MyEntityJpaRepository
import com.modulythe.framework.domain.ddd.DDD
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
@DDD.RepositoryAdapter(description = "JPA implementation")
class MyEntityRepositoryAdapter(
    private val jpaRepository: MyEntityJpaRepository,
    private val mapper: MyEntityMapper
) : MyEntityRepositoryPort {

    override fun save(myEntity: MyEntity): MyEntity =
        mapper.mapToDomain(jpaRepository.save(mapper.mapToEntity(myEntity)))

    override fun findById(id: MyEntityId): MyEntity? =
        jpaRepository.findByIdOrNull(UUID.fromString(id.value))?.let(mapper::mapToDomain)
}
