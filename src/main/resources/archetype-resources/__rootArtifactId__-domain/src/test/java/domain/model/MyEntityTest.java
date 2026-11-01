package ${package}.domain.model;

import com.modulythe.framework.domain.exception.BusinessException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class MyEntityTest {

    @Test
    void createsANewAggregate() {
        MyEntity myEntity = MyEntity.create("  First  ");

        assertThat(myEntity.getId()).isNotNull();
        assertThat(myEntity.getName()).isEqualTo("First");
        assertThat(myEntity.getVersion()).isEqualTo(-1);
        assertThat(myEntity.getLastModified()).isNotNull();
    }

    @Test
    void rejectsABlankName() {
        assertThatExceptionOfType(BusinessException.class)
                .isThrownBy(() -> MyEntity.create(" "))
                .satisfies(exception -> assertThat(exception.getBusinessErrors().getFirst().getCode())
                        .isEqualTo(MyEntity.NAME_BLANK));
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
}
