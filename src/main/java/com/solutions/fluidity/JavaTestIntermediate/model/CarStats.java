package com.solutions.fluidity.JavaTestIntermediate.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CarStats {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String stats;
    @ManyToOne
    private Car car;
}
