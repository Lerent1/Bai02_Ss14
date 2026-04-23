package org.example.bai02_ss14.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;

    private int quantity;

    private Long productId; // ✅ thêm field

    public Order() {}

    public Order(String status, int quantity, Long productId) {
        this.status = status;
        this.quantity = quantity;
        this.productId = productId;
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public int getQuantity() {
        return quantity;
    }

    public Long getProductId() {   // ✅ FIX
        return productId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setProductId(Long productId) { // ✅ thêm setter
        this.productId = productId;
    }
}