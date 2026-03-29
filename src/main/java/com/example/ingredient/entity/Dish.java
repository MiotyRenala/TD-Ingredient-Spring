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
public class Dish {
    @Id
    private Integer id;
    private Double price;
    private String name;
    @Enumerated(EnumType.STRING)
    private DishTypeEnum dishType;
    @OneToMany
    private List<DishIngredient> dishIngredients;

}
