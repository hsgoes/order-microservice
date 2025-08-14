package com.itau.order.microservice.infrastructure.entity;

import com.itau.order.microservice.application.domain.History;
import com.itau.order.microservice.application.enums.OrderState;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Embeddable
@Getter
class HistoryId implements Serializable {
    protected UUID orderId;
    protected LocalDateTime timestamp;
}

@Entity
@Table(name = "history")
public class HistoryEntity {

    @EmbeddedId
    private HistoryId id;

    private String status;

    @MapsId("orderId")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id")
    private OrderEntity order;

    private HistoryEntity() {}

    public HistoryEntity(History history, OrderEntity orderEntity) {
        this.id = new HistoryId();
        this.id.orderId = orderEntity.getId();
        this.id.timestamp = history.getTimestamp();
        this.status = history.getState().name();
        this.order = orderEntity;
    }

    public History toDomain() {
        return History.from(
                OrderState.valueOf(this.status),
                this.id.getTimestamp()
        );
    }
}
