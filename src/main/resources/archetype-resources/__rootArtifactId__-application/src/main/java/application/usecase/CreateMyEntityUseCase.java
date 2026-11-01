package ${package}.application.usecase;

import ${package}.domain.model.MyEntity;
import com.modulythe.framework.domain.ddd.DDD;

@DDD.ApplicationService
public interface CreateMyEntityUseCase {

    record Command(String name) {
    }

    MyEntity execute(Command command);
}
