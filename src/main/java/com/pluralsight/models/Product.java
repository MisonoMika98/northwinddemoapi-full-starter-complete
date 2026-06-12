package com.pluralsight.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product
{
    @Id
    @Column(name="ProductID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(name = "ProductName")
    private String productName;

    @Column(name="UnitPrice")
    private double unitPrice;

    @Column(name="UnitsInStock")
    private Integer unitsInStock;

    @Column(name="CategoryID")
    private Integer categoryId;
}
