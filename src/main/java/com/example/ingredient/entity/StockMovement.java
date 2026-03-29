package com.example.ingredient.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class StockMovement {
    @Id
    private Integer id;
    @Enumerated(EnumType.STRING)
    private MovementTypeEnum type;
    private Instant creationDatetime;
    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "value_quantity")
    private StockValue value;


}
