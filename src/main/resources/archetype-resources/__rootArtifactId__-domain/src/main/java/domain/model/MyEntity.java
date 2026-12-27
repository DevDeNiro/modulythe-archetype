package ${package}.domain.model;

import com.modulythe.framework.domain.ddd.BaseAggregateRoot;
import com.modulythe.framework.domain.ddd.DDD;
import com.modulythe.framework.domain.exception.BusinessException;
import com.modulythe.framework.domain.exception.ErrorCategory;
import org.apache.commons.lang3.StringUtils;

import java.time.Instant;
import java.util.Objects;

/**
 * Sample immutable Aggregate Root: rename or replace it.
 * <ul>
 *     <li>private constructor: instances come from {@code create(name)} or the {@link Builder};</li>
 *     <li>all properties are final;</li>
 *     <li>behaviors return a new aggregate built from {@code toBuilder()}, which keeps the version, the last
 *     modification date and the pending domain events of this one;</li>
 *     <li>{@code Builder.build()} checks the invariants and records the modification;</li>
 *     <li>{@code Builder.rehydrate()} rebuilds a persisted aggregate with its stored version and last modification
 *     date.</li>
 * </ul>
 */
@DDD.BaseAggregateRoot(description = "Sample aggregate")
public final class MyEntity extends BaseAggregateRoot<MyEntityId> {

    public static final String NAME_BLANK = "MY_ENTITY_NAME_BLANK";

    private final String name;

    private MyEntity(MyEntityId id, String name) {
        super(id);
        this.name = name;
    }

    public static MyEntity create(String name) {
        return builder(MyEntityId.generate()).name(name).build();
    }

    public static Builder builder(MyEntityId id) {
        return new Builder(id, null);
    }

    public MyEntity rename(String newName) {
        return toBuilder().name(newName).build();
    }

    public Builder toBuilder() {
        return new Builder(getId(), this).name(name);
    }

    public String getName() {
        return name;
    }

    public static final class Builder {

        private final MyEntityId id;
        private final MyEntity previous;
        private String name;
        private long version = NEW_VERSION;
        private Instant lastModified;

        private Builder(MyEntityId id, MyEntity previous) {
            this.id = Objects.requireNonNull(id, "id must not be null");
            this.previous = previous;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder version(long version) {
            this.version = version;
            return this;
        }

        public Builder lastModified(Instant lastModified) {
            this.lastModified = lastModified;
            return this;
        }

        /**
         * Builds a new state of the aggregate and records the modification.
         */
        public MyEntity build() {
            MyEntity myEntity = assemble();
            if (Objects.nonNull(previous)) {
                myEntity.inheritFrom(previous);
            }
            myEntity.recordModification();
            return myEntity;
        }

        /**
         * Rebuilds a persisted aggregate, keeping its stored version and last modification date.
         */
        public MyEntity rehydrate() {
            MyEntity myEntity = assemble();
            myEntity.restoreMetadata(version,
                    Objects.requireNonNull(lastModified, "A persisted MyEntity has a last modification date"));
            return myEntity;
        }

        private MyEntity assemble() {
            if (StringUtils.isBlank(name)) {
                throw BusinessException.of(ErrorCategory.VALIDATION, NAME_BLANK, "MyEntity name must not be blank");
            }
            return new MyEntity(id, name.strip());
        }
    }
}
