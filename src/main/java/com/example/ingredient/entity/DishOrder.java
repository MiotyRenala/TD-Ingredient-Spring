package com.example.ingredient.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class DishOrder {
    @Id
    private Integer id;
    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "dish_id")
    private Dish dish;
    private Integer quantity;

}
