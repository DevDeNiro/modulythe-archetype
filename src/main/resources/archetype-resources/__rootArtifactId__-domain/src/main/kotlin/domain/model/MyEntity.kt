package ${package}.domain.model

import com.modulythe.framework.domain.ddd.BaseRootAggregate
import com.modulythe.framework.domain.ddd.DDD
import com.modulythe.framework.domain.exception.BusinessException
import org.apache.commons.lang3.StringUtils
import java.time.LocalDateTime

/**
 * Sample immutable Aggregate Root: rename or replace it.
 * - private constructor: instances come from `create(name)` or the [Builder];
 * - all properties are `val`;
 * - `toBuilder()` copies the current state, including version and lastModified;
 * - behaviors return a new aggregate instead of mutating this one;
 * - `Builder.build()` checks the invariants and records the modification.
 */
@DDD.BaseAggregateRoot(description = "Sample aggregate")
class MyEntity private constructor(
    id: MyEntityId,
    val name: String
) : BaseRootAggregate<MyEntity, MyEntityId>(MyEntity::class.java, id) {

    fun rename(newName: String?): MyEntity = toBuilder().name(newName).build()

    fun toBuilder(): Builder = Builder(id)
        .name(name)
        .version(version)
        .lastModified(lastModified)

    class Builder(private val id: MyEntityId) {
        private var name: String? = null
        private var version: Long = -1
        private var lastModified: LocalDateTime? = null

        fun name(name: String?) = apply { this.name = name }

        fun version(version: Long) = apply { this.version = version }

        fun lastModified(lastModified: LocalDateTime?) = apply { this.lastModified = lastModified }

        fun build(): MyEntity {
            val validName = name?.takeIf { StringUtils.isNotBlank(it) }
                ?: throw BusinessException("MyEntity name must not be blank", NAME_BLANK)
            val myEntity = MyEntity(id, validName.trim())
            myEntity.version = version
            myEntity.lastModified = lastModified
            // Every built state is traced automatically.
            myEntity.recordModification()
            return myEntity
        }
    }

    companion object {
        const val NAME_BLANK = "MY_ENTITY_NAME_BLANK"

        fun create(name: String?): MyEntity = Builder(MyEntityId.generate()).name(name).build()
    }
}
