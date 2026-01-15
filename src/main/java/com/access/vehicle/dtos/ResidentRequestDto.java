package com.access.vehicle.dtos;


import com.access.vehicle.entity.ResidentType;
import com.access.vehicle.entity.Vehicle;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;
import lombok.Setter;

import java.util.List;

@Data
@Builder
public class ResidentRequestDto {
    private String firstName;

    private String lastName;

    private String flatNo;

    private long mobileNO;

    private String email;

    @Enumerated(EnumType.STRING)
    private ResidentType residentType;

    private List<Vehicle> vehicleList;

}
