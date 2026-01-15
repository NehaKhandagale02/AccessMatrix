package com.access.vehicle.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;

    private String registrationNumber;

    private String vName;

    private String color;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    private LocalDateTime associationActivatedAt;

    private LocalDateTime associationDeactivatedAt;

    private boolean isVehicleActive;

    //many to one mapping with resident
    //resident - Resident , many vehicles - One Resident
    @ManyToOne(fetch = FetchType.LAZY)
    //@ManyToOne
    @JoinColumn(name = "resident_id")
    @JsonIgnore
    private Resident resident;
}
