package ${package}.infrastructure.persistence.repository

import ${package}.infrastructure.persistence.entity.MyEntityDbo
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface MyEntityJpaRepository : JpaRepository<MyEntityDbo, UUID>
