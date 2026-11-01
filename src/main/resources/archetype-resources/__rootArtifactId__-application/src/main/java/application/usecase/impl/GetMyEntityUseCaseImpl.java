package ${package}.application.usecase.impl;

import ${package}.application.usecase.GetMyEntityUseCase;
import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import ${package}.domain.port.MyEntityRepositoryPort;
import com.modulythe.framework.domain.ddd.DDD;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@DDD.ApplicationServiceImpl
public class GetMyEntityUseCaseImpl implements GetMyEntityUseCase {

    private final MyEntityRepositoryPort myEntityRepository;

    public GetMyEntityUseCaseImpl(MyEntityRepositoryPort myEntityRepository) {
        this.myEntityRepository = myEntityRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MyEntity> execute(MyEntityId id) {
        return myEntityRepository.findById(id);
    }
}
