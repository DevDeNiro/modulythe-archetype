package ${package}.domain.model

import com.modulythe.framework.domain.exception.BusinessException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class MyEntityTest {

    @Test
    fun `creates a new aggregate`() {
        val myEntity = MyEntity.create("  First  ")

        assertThat(myEntity.id).isNotNull()
        assertThat(myEntity.name).isEqualTo("First")
        assertThat(myEntity.version).isEqualTo(-1L)
        assertThat(myEntity.lastModified).isNotNull()
    }

    @Test
    fun `rejects a blank name`() {
        val exception = assertThrows<BusinessException> { MyEntity.create(" ") }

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
}
