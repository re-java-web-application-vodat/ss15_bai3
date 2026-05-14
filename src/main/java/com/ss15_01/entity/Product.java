package com.ss15_01.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Danh mục sản phẩm
    @Column(nullable = false)
    private String category;

    // Tên sản phẩm
    @Column(nullable = false)
    private String name;

    // Giá sản phẩm
    @Column(nullable = false)
    private Double price;

    // Số lượng tồn kho
    @Column(nullable = false)
    private Integer stockQuantity;
}
