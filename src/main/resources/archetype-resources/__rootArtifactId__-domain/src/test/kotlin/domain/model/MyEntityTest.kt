package ${package}.domain.model

import com.modulythe.framework.domain.ddd.BaseAggregateRoot
import com.modulythe.framework.domain.exception.BusinessException
import com.modulythe.framework.domain.exception.ErrorCategory
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.Instant

class MyEntityTest {

    @Test
    fun `creates a new aggregate`() {
        val myEntity = MyEntity.create("  First  ")

        assertThat(myEntity.id).isNotNull()
        assertThat(myEntity.name).isEqualTo("First")
        assertThat(myEntity.version).isEqualTo(BaseAggregateRoot.NEW_VERSION)
        assertThat(myEntity.lastModified).isNotNull()
    }

    @Test
    fun `rejects a blank name`() {
        val exception = assertThrows<BusinessException> { MyEntity.create(" ") }

        assertThat(exception.category).isEqualTo(ErrorCategory.VALIDATION)
        assertThat(exception.businessErrors.first().code).isEqualTo(MyEntity.NAME_BLANK)
    }

    @Test
    fun `rename returns a new aggregate and leaves the original unchanged`() {
        val original = MyEntity.create("First")

        val renamed = original.rename("Second")

        assertThat(renamed).isNotSameAs(original)
        assertThat(renamed.id).isEqualTo(original.id)
        assertThat(renamed.name).isEqualTo("Second")
        assertThat(original.name).isEqualTo("First")
    }

    @Test
    fun `rehydrate keeps the persisted metadata and a new state keeps the version`() {
        val lastModified = Instant.parse("2026-01-01T00:00:00Z")

        val persisted = MyEntity.Builder(MyEntityId.generate())
            .name("First")
            .version(3)
            .lastModified(lastModified)
            .rehydrate()
        val renamed = persisted.rename("Second")

        assertThat(persisted.version).isEqualTo(3)
        assertThat(persisted.lastModified).isEqualTo(lastModified)
        assertThat(renamed.version).isEqualTo(3)
        assertThat(renamed.lastModified).isAfter(lastModified)
    }
}
