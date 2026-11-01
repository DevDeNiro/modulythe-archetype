package ${package}.domain.port

import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import com.modulythe.framework.domain.ddd.DDD

/**
 * Outbound port, implemented by the infrastructure module.
 */
@DDD.DomainRepository
interface MyEntityRepositoryPort {

    fun save(myEntity: MyEntity): MyEntity

    fun findById(id: MyEntityId): MyEntity?
}
