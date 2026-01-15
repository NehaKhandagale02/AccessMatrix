package com.access.vehicle.dtos;

import com.access.vehicle.entity.VehicleType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class VehicleRequestDto {

    private String registrationNumber;

    private String vName;

    private String color;

    private VehicleType type;

    private int residentId;


}
