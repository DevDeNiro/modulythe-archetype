package ${package}.domain.port;

import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import com.modulythe.framework.domain.ddd.DDD;

import java.util.Optional;

/**
 * Outbound port, implemented by the infrastructure module.
 */
@DDD.DomainRepository
public interface MyEntityRepositoryPort {

    MyEntity save(MyEntity myEntity);

    Optional<MyEntity> findById(MyEntityId id);
}
