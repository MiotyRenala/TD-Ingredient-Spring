package com.example.ingredient.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customer_Order")
public class Order {
    @Id
    private Integer id;
    private String reference;
    private Instant creationDatetime;
    @OneToMany
    private List<DishOrder> dishOrderList;

}
