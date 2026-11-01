package ${package}.domain.model

import com.modulythe.framework.domain.ddd.BaseValueObject
import com.modulythe.framework.domain.ddd.DDD
import com.modulythe.framework.domain.model.UniqueId

/**
 * Identifier of [MyEntity], backed by modulythe's [UniqueId] (UUID).
 */
@DDD.ValueObject
class MyEntityId private constructor(private val uniqueId: UniqueId) :
    BaseValueObject<MyEntityId>(MyEntityId::class.java) {

    val value: String
        get() = uniqueId.value

    override fun attributesToIncludeInEqualityCheck(): List<Any> = listOf(uniqueId)

    override fun toString(): String = value

    companion object {
        fun generate(): MyEntityId = MyEntityId(UniqueId.generate())

        fun of(uuid: String): MyEntityId = MyEntityId(UniqueId.of(uuid))
    }
}
