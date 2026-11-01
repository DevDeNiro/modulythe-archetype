package ${package}.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "my_entity")
public class MyEntityDbo {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    /**
     * Optimistic locking. {@code null} means "not persisted yet".
     */
    @Version
    private Long version;

    @Column(nullable = false)
    private LocalDateTime lastModified;

    protected MyEntityDbo() {
        // Required by JPA
    }

    public MyEntityDbo(UUID id, String name, Long version, LocalDateTime lastModified) {
        this.id = id;
        this.name = name;
        this.version = version;
        this.lastModified = lastModified;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getVersion() {
        return version;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }
}
