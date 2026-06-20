package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Gender is mandatory")
    @Size(max=1)
    private char gender;

    @NotNull(message = "Birthdate cannot be null")
    private Date birthDate;

    @NotNull(message = "weight cannot be null")
    @Column(columnDefinition = "decimal(10,2)")
    private Double weight;

    @NotNull(message = "height cannot be null")
    @Column(columnDefinition = "decimal(10,2)")
    private Double height;

    @Column(columnDefinition = "decimal(10,2)")
    private Double dailyKcal;

    @Column(columnDefinition = "decimal(10,2)")
    private Double dailyProtein;

    @Column(columnDefinition = "decimal(10,2)")
    private Double dailyFat;

    @Column(columnDefinition = "decimal(10,2)")
    private Double dailyCarbs;

    @NotNull(message = "MealsCount cannot be null")
    private Integer mealsCount;

    @Column(columnDefinition = "decimal(10,2)")
    private Double wilks;

    @Column(columnDefinition = "decimal(10,2)")
    private Double totalKGs;

    @OneToOne
    @JoinColumn(name = "app_user_id", referencedColumnName = "id", unique = true, nullable = false)
    private AppUser appUser;
}
