package ${package}.application.usecase

import ${package}.domain.model.MyEntity
import com.modulythe.framework.domain.ddd.DDD

@DDD.ApplicationService
fun interface CreateMyEntityUseCase {

    data class Command(val name: String?)

    fun execute(command: Command): MyEntity
}
