package ${package}.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.Version
import java.time.LocalDateTime
import java.util.UUID

/**
 * JPA is not designed for immutable classes: properties are `var` (the domain aggregate stays immutable).
 */
@Entity
@Table(name = "my_entity")
class MyEntityDbo(
    @Id
    var id: UUID,

    @Column(nullable = false)
    var name: String,

    /** Optimistic locking. `null` means "not persisted yet". */
    @Version
    var version: Long?,

    @Column(nullable = false)
    var lastModified: LocalDateTime
)
