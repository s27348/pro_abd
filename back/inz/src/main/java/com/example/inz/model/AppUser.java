package com.example.inz.model;

import com.example.inz.enums.AppUserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@EntityListeners(AuditingEntityListener.class)
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Username is mandatory")
    @Size(max=30)
    private String username;

    @NotBlank(message = "Password is mandatory")
    @Size(max=100)
    private String password;

    @NotBlank(message = "EMail is mandatory")
    @Size(max=100)
    private String email;

    @CreatedDate
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private AppUserRole appUserRole;

    //asocjacja user -> friend <- user
    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Friend> sentFriendRequests;

    @OneToMany(mappedBy = "friendUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Friend> receivedFriendRequests;
    //-----

    //asocjacja user-bodymeasurement
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<BodyMeasurement> bodyMeasurements;

    //asocjacja user-dailyusermeal
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<DailyUserMeal> dailyUserMeals;

    //asocjacja 1-1 user - userprofile
    @OneToOne(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private UserProfile userProfile;

    //asocjacja user-playlist
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Playlist> playlists;

    //asocjacja user-userplan
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<UserPlan> userPlans;

    //asocjacja user->workout
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Workout> workouts;

}
