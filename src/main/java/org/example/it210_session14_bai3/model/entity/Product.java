package org.example.it210_session14_bai3.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stock")
    private int stock;

    // Bắt buộc phải có để xử lý chống "Bán lố" (Over-selling)
    @Version
    @Column(name = "version")
    private Integer version;

    public Product() {}
    public Product(int stock) { this.stock = stock; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }
}