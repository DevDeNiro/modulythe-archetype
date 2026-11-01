package ${package}.domain.model;

import com.modulythe.framework.domain.ddd.BaseRootAggregate;
import com.modulythe.framework.domain.ddd.DDD;
import com.modulythe.framework.domain.exception.BusinessException;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Sample immutable Aggregate Root: rename or replace it.
 * <ul>
 *     <li>private constructor: instances come from {@code create(name)} or the {@link Builder};</li>
 *     <li>all properties are final;</li>
 *     <li>{@code toBuilder()} copies the current state, including version and lastModified;</li>
 *     <li>behaviors return a new aggregate instead of mutating this one;</li>
 *     <li>{@code Builder.build()} checks the invariants and records the modification.</li>
 * </ul>
 */
@DDD.BaseAggregateRoot(description = "Sample aggregate")
public final class MyEntity extends BaseRootAggregate<MyEntity, MyEntityId> {

    public static final String NAME_BLANK = "MY_ENTITY_NAME_BLANK";

    private final String name;

    private MyEntity(MyEntityId id, String name) {
        super(MyEntity.class, id);
        this.name = name;
    }

    public static MyEntity create(String name) {
        return builder(MyEntityId.generate()).name(name).build();
    }

    public static Builder builder(MyEntityId id) {
        return new Builder(id);
    }

    public MyEntity rename(String newName) {
        return toBuilder().name(newName).build();
    }

    public Builder toBuilder() {
        return builder(getId())
                .name(name)
                .version(version)
                .lastModified(lastModified);
    }

    public String getName() {
        return name;
    }

    public static final class Builder {

        private final MyEntityId id;
        private String name;
        private long version = -1;
        private LocalDateTime lastModified;

        private Builder(MyEntityId id) {
            this.id = Objects.requireNonNull(id, "id cannot be null");
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder version(long version) {
            this.version = version;
            return this;
        }

        public Builder lastModified(LocalDateTime lastModified) {
            this.lastModified = lastModified;
            return this;
        }

        public MyEntity build() {
            if (StringUtils.isBlank(name)) {
                throw new BusinessException("MyEntity name must not be blank", NAME_BLANK);
            }
            MyEntity myEntity = new MyEntity(id, name.strip());
            myEntity.version = version;
            myEntity.lastModified = lastModified;
            // Every built state is traced automatically.
            myEntity.recordModification();
            return myEntity;
        }
    }
}
