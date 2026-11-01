package ${package}.infrastructure.persistence.adapter;

import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import ${package}.domain.port.MyEntityRepositoryPort;
import ${package}.infrastructure.persistence.mapper.MyEntityMapper;
import ${package}.infrastructure.persistence.repository.MyEntityJpaRepository;
import com.modulythe.framework.domain.ddd.DDD;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@DDD.RepositoryAdapter(description = "JPA implementation")
public class MyEntityRepositoryAdapter implements MyEntityRepositoryPort {

    private final MyEntityJpaRepository jpaRepository;
    private final MyEntityMapper mapper;

    public MyEntityRepositoryAdapter(MyEntityJpaRepository jpaRepository, MyEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public MyEntity save(MyEntity myEntity) {
        return mapper.mapToDomain(jpaRepository.save(mapper.mapToEntity(myEntity)));
    }

    @Override
    public Optional<MyEntity> findById(MyEntityId id) {
        return jpaRepository.findById(UUID.fromString(id.value())).map(mapper::mapToDomain);
    }
}
