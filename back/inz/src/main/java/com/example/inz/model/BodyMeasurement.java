package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class BodyMeasurement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Date cannot be null")
    private Date measurementDate;

    @NotNull(message = "Weight cannot be null")
    @Column(columnDefinition = "decimal(10,2)")
    private Double weight;

    @NotNull(message = "Height cannot be null")
    @Column(columnDefinition = "decimal(10,2)")
    private Double height;

    //user-bodymeasurement
    @ManyToOne
    @JoinColumn(name = "appUserId", nullable = false)
    @ToString.Exclude
    private AppUser appUser;



}
