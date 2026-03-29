package com.example.ingredient.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Ingredient {
    @Id
    private Integer id;
    private String name;
    @Enumerated(EnumType.STRING)
    private CategoryEnum category;
    private Double price;
    @OneToMany
    private List<StockMovement> stockMovementList;


}
