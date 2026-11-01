package ${package}.application.usecase;

import ${package}.domain.model.MyEntity;
import ${package}.domain.model.MyEntityId;
import com.modulythe.framework.domain.ddd.DDD;

import java.util.Optional;

@DDD.ApplicationService
public interface GetMyEntityUseCase {

    Optional<MyEntity> execute(MyEntityId id);
}
