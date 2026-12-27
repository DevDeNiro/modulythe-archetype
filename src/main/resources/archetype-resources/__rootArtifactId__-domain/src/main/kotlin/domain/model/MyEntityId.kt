package ${package}.domain.model

import com.modulythe.framework.domain.ddd.BaseValueObject
import com.modulythe.framework.domain.ddd.DDD
import com.modulythe.framework.domain.model.UniqueId
import java.util.UUID

/**
 * Identifier of [MyEntity], backed by modulythe's [UniqueId] (UUID).
 */
@DDD.ValueObject
class MyEntityId private constructor(private val uniqueId: UniqueId) : BaseValueObject() {

    val value: String
        get() = uniqueId.value

    val uuid: UUID
        get() = uniqueId.uuid

    override fun attributesToIncludeInEqualityCheck(): List<Any> = listOf(uniqueId)

    override fun toString(): String = value

    companion object {
        fun generate(): MyEntityId = MyEntityId(UniqueId.generate())

        fun of(uuid: String): MyEntityId = MyEntityId(UniqueId.of(uuid))

        fun of(uuid: UUID): MyEntityId = MyEntityId(UniqueId.of(uuid))
    }
}
