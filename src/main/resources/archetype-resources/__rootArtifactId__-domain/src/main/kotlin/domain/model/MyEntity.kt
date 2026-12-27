package ${package}.domain.model

import com.modulythe.framework.domain.ddd.BaseAggregateRoot
import com.modulythe.framework.domain.ddd.DDD
import com.modulythe.framework.domain.exception.BusinessException
import com.modulythe.framework.domain.exception.ErrorCategory
import org.apache.commons.lang3.StringUtils
import java.time.Instant

/**
 * Sample immutable Aggregate Root: rename or replace it.
 * - private constructor: instances come from `create(name)` or the [Builder];
 * - all properties are `val`;
 * - behaviors return a new aggregate built from `toBuilder()`, which keeps the version, the last modification date
 *   and the pending domain events of this one;
 * - `Builder.build()` checks the invariants and records the modification;
 * - `Builder.rehydrate()` rebuilds a persisted aggregate with its stored version and last modification date.
 */
@DDD.BaseAggregateRoot(description = "Sample aggregate")
class MyEntity private constructor(
    id: MyEntityId,
    val name: String
) : BaseAggregateRoot<MyEntityId>(id) {

    fun rename(newName: String?): MyEntity = toBuilder().name(newName).build()

    fun toBuilder(): Builder = Builder(id, previous = this).name(name)

    class Builder(private val id: MyEntityId, private val previous: MyEntity? = null) {
        private var name: String? = null
        private var version: Long = BaseAggregateRoot.NEW_VERSION
        private var lastModified: Instant? = null

        fun name(name: String?) = apply { this.name = name }

        fun version(version: Long) = apply { this.version = version }

        fun lastModified(lastModified: Instant?) = apply { this.lastModified = lastModified }

        /** Builds a new state of the aggregate and records the modification. */
        fun build(): MyEntity = assemble().also { myEntity ->
            previous?.let { myEntity.inheritFrom(it) }
            myEntity.recordModification()
        }

        /** Rebuilds a persisted aggregate, keeping its stored version and last modification date. */
        fun rehydrate(): MyEntity = assemble().also { myEntity ->
            myEntity.restoreMetadata(version, checkNotNull(lastModified) { "A persisted MyEntity has a last modification date" })
        }

        private fun assemble(): MyEntity {
            val validName = name?.takeIf { StringUtils.isNotBlank(it) }
                ?: throw BusinessException.of(ErrorCategory.VALIDATION, NAME_BLANK, "MyEntity name must not be blank")
            return MyEntity(id, validName.trim())
        }
    }

    companion object {
        const val NAME_BLANK = "MY_ENTITY_NAME_BLANK"

        fun create(name: String?): MyEntity = Builder(MyEntityId.generate()).name(name).build()
    }
}
