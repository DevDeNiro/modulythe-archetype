package ${package}.application.usecase.impl;

import ${package}.application.usecase.CreateMyEntityUseCase;
import ${package}.domain.model.MyEntity;
import ${package}.domain.port.MyEntityRepositoryPort;
import com.modulythe.framework.domain.ddd.DDD;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DDD.ApplicationServiceImpl
public class CreateMyEntityUseCaseImpl implements CreateMyEntityUseCase {

    private final MyEntityRepositoryPort myEntityRepository;

    public CreateMyEntityUseCaseImpl(MyEntityRepositoryPort myEntityRepository) {
        this.myEntityRepository = myEntityRepository;
    }

    @Override
    @Transactional
    public MyEntity execute(Command command) {
        return myEntityRepository.save(MyEntity.create(command.name()));
    }
}
