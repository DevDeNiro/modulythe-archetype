package ${package}.application.usecase

import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import com.modulythe.framework.domain.ddd.DDD

@DDD.ApplicationService
fun interface GetMyEntityUseCase {

    fun execute(id: MyEntityId): MyEntity?
}
