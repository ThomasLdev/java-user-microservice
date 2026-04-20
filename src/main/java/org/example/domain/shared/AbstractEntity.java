package org.example.domain.shared;

import jakarta.persistence.MappedSuperclass;

import java.io.Serializable;

@MappedSuperclass
public abstract class AbstractEntity {
    public abstract Serializable getId();

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;

        if (!(object instanceof AbstractEntity that)) return false;

        Serializable myId = getId();
        return myId != null && myId.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
