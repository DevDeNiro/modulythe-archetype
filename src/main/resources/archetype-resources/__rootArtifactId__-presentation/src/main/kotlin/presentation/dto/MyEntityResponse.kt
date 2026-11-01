package ${package}.presentation.dto

import ${package}.domain.model.MyEntity

data class MyEntityResponse(val id: String, val name: String) {

    companion object {
        fun from(myEntity: MyEntity) = MyEntityResponse(myEntity.id.value, myEntity.name)
    }
}
