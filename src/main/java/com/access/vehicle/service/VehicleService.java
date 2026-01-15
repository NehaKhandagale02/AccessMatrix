package com.access.vehicle.service;

import com.access.vehicle.dtos.ResidentRequestDto;
import com.access.vehicle.dtos.VehicleRequestDto;
import com.access.vehicle.entity.Resident;
import com.access.vehicle.entity.Vehicle;

public interface VehicleService {

    Vehicle createVehicle(VehicleRequestDto vehicleDto);



}
