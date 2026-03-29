package com.example.ingredient.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "dish_ingredient")
public class DishIngredient {
    @Getter
    @Setter
    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "dish_id", nullable = false)
    private Dish dish;
    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;
    private Double quantity;
    private Unit unit;

}
