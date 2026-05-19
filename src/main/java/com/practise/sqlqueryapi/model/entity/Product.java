package com.practise.sqlqueryapi.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "category")
    private String category;

    @Column(name = "discount")
    private Integer discount;

    @Column(name = "image")
    private String image;

    @Column(name = "name")
    private String name;

    @Column(name = "old_price")
    private Double oldPrice;

    @Column(name = "price")
    private Double price;

    @Column(name = "price_value")
    private Double priceValue;

    @Column(name = "rating")
    private Integer rating;
}