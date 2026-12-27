package ${package}.domain.model;

import com.modulythe.framework.domain.ddd.BaseAggregateRoot;
import com.modulythe.framework.domain.exception.BusinessException;
import com.modulythe.framework.domain.exception.ErrorCategory;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class MyEntityTest {

    @Test
    void createsANewAggregate() {
        MyEntity myEntity = MyEntity.create("  First  ");

        assertThat(myEntity.getId()).isNotNull();
        assertThat(myEntity.getName()).isEqualTo("First");
        assertThat(myEntity.getVersion()).isEqualTo(BaseAggregateRoot.NEW_VERSION);
        assertThat(myEntity.getLastModified()).isNotNull();
    }

    @Test
    void rejectsABlankName() {
        assertThatExceptionOfType(BusinessException.class)
                .isThrownBy(() -> MyEntity.create(" "))
                .satisfies(exception -> {
                    assertThat(exception.getCategory()).isEqualTo(ErrorCategory.VALIDATION);
                    assertThat(exception.getBusinessErrors().getFirst().code()).isEqualTo(MyEntity.NAME_BLANK);
                });
    }

    @Test
    void renameReturnsANewAggregateAndLeavesTheOriginalUnchanged() {
        MyEntity original = MyEntity.create("First");

        MyEntity renamed = original.rename("Second");

        assertThat(renamed).isNotSameAs(original);
        assertThat(renamed.getId()).isEqualTo(original.getId());
        assertThat(renamed.getName()).isEqualTo("Second");
        assertThat(original.getName()).isEqualTo("First");
    }

    @Test
    void rehydrateKeepsThePersistedMetadataAndANewStateKeepsTheVersion() {
        Instant lastModified = Instant.parse("2026-01-01T00:00:00Z");

        MyEntity persisted = MyEntity.builder(MyEntityId.generate())
                .name("First")
                .version(3)
                .lastModified(lastModified)
                .rehydrate();
        MyEntity renamed = persisted.rename("Second");

        assertThat(persisted.getVersion()).isEqualTo(3);
        assertThat(persisted.getLastModified()).isEqualTo(lastModified);
        assertThat(renamed.getVersion()).isEqualTo(3);
        assertThat(renamed.getLastModified()).isAfter(lastModified);
    }
}
