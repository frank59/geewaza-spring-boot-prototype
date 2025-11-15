package com.geewaza.prototype.architecture.domain;


import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@AllArgsConstructor
public abstract class AbstractEntity implements Serializable {

    private final String id;
    private OffsetDateTime createdTime = OffsetDateTime.now();
    private String createdBy;
    private String updatedBy;
    private OffsetDateTime updatedTime = OffsetDateTime.now();

    public void update(String operatorId) {
        this.updatedBy = operatorId;
        this.updatedTime = OffsetDateTime.now();
    }

    protected AbstractEntity(final AbstractEntityBuilder<?, ?> b) {
        this.id = b.id;
        if (Objects.nonNull(b.createdTime)) {
            this.createdTime = b.createdTime;
        }

        this.createdBy = b.createdBy;
        this.updatedBy = b.updatedBy;
        if (Objects.nonNull(b.updatedTime)) {
            this.updatedTime = b.updatedTime;
        }
    }
}
