package ua.model;

import java.util.Objects;
import java.util.UUID;

public abstract class AbstractEntity {
    protected String id;

    public AbstractEntity() {
        this.id = UUID.randomUUID().toString(); // унікальний ID
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbstractEntity)) return false;
        AbstractEntity that = (AbstractEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
