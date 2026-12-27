package ${package}.domain.model;

import com.modulythe.framework.domain.ddd.BaseValueObject;
import com.modulythe.framework.domain.ddd.DDD;
import com.modulythe.framework.domain.model.UniqueId;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Identifier of {@link MyEntity}, backed by modulythe's {@link UniqueId} (UUID).
 */
@DDD.ValueObject
public final class MyEntityId extends BaseValueObject {

    private final UniqueId value;

    private MyEntityId(UniqueId value) {
        this.value = Objects.requireNonNull(value, "value must not be null");
    }

    public static MyEntityId generate() {
        return new MyEntityId(UniqueId.generate());
    }

    public static MyEntityId of(String uuid) {
        return new MyEntityId(UniqueId.of(uuid));
    }

    public static MyEntityId of(UUID uuid) {
        return new MyEntityId(UniqueId.of(uuid));
    }

    public String value() {
        return value.getValue();
    }

    public UUID uuid() {
        return value.getUuid();
    }

    @Override
    protected List<UniqueId> attributesToIncludeInEqualityCheck() {
        return List.of(value);
    }

    @Override
    public String toString() {
        return value();
    }
}
