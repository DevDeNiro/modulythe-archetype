package ${package}.application.usecase.impl

import ${package}.application.usecase.GetMyEntityUseCase
import ${package}.domain.model.MyEntity
import ${package}.domain.model.MyEntityId
import ${package}.domain.port.MyEntityRepositoryPort
import com.modulythe.framework.domain.ddd.DDD
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@DDD.ApplicationServiceImpl
class GetMyEntityUseCaseImpl(
    private val myEntityRepository: MyEntityRepositoryPort
) : GetMyEntityUseCase {

    @Transactional(readOnly = true)
    override fun execute(id: MyEntityId): MyEntity? = myEntityRepository.findById(id)
}
