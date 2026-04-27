package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "ui_stock_balances")
@Data
public class StockBalances {
    @Embeddable
    @Data
    public static class StockId{

        @Column(name = "warehouse_id")
        private Long warehouseId;

        @Column(name = "product_id")
        private Long productId;
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof StockId)) return false;
            StockId that = (StockId) o;
            return warehouseId.equals(that.warehouseId) &&
                    productId.equals(that.productId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(warehouseId, productId);
        }
    }

    @EmbeddedId
    private StockId id = new StockId();

    @ManyToOne
    @MapsId("warehouseId")
    @JoinColumn(name = "warehouse_id")
    private Warehouses warehouse;

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private Products product;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Long quantity;

    @Column(length = 50)
    private String stockReporting;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime lastUpdated;
}

