package ${package}.domain.model;

import com.modulythe.framework.domain.ddd.BaseValueObject;
import com.modulythe.framework.domain.ddd.DDD;
import com.modulythe.framework.domain.model.UniqueId;

import java.util.List;
import java.util.Objects;

/**
 * Identifier of {@link MyEntity}, backed by modulythe's {@link UniqueId} (UUID).
 */
@DDD.ValueObject
public final class MyEntityId extends BaseValueObject<MyEntityId> {

    private final UniqueId value;

    private MyEntityId(UniqueId value) {
        super(MyEntityId.class);
        this.value = Objects.requireNonNull(value, "value cannot be null");
    }

    public static MyEntityId generate() {
        return new MyEntityId(UniqueId.generate());
    }

    public static MyEntityId of(String uuid) {
        return new MyEntityId(UniqueId.of(uuid));
    }

    public String value() {
        return value.getValue();
    }

    @Override
    protected List<Object> attributesToIncludeInEqualityCheck() {
        return List.of(value);
    }

    @Override
    public String toString() {
        return value();
    }
}
