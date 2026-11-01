package ${package}.application.usecase.impl

import ${package}.application.usecase.CreateMyEntityUseCase
import ${package}.domain.model.MyEntity
import ${package}.domain.port.MyEntityRepositoryPort
import com.modulythe.framework.domain.ddd.DDD
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@DDD.ApplicationServiceImpl
class CreateMyEntityUseCaseImpl(
    private val myEntityRepository: MyEntityRepositoryPort
) : CreateMyEntityUseCase {

    @Transactional
    override fun execute(command: CreateMyEntityUseCase.Command): MyEntity =
        myEntityRepository.save(MyEntity.create(command.name))
}
