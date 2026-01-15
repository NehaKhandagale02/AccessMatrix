package com.access.vehicle.dtos;

import com.access.vehicle.entity.ResidentType;
import com.access.vehicle.entity.Vehicle;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResidentResponseDto {

    private String firstName;

    private String lastName;

    private String flatNo;

    private long mobileNO;

    private String email;

    private ResidentType residentType;

    private List<Vehicle> vehicles;
}
