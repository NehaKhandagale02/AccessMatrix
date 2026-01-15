package com.access.vehicle.controller;

import com.access.vehicle.dtos.VehicleRequestDto;
import com.access.vehicle.entity.Vehicle;
import com.access.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/create")
    public ResponseEntity<?> createVehicle(@RequestBody VehicleRequestDto dto) {
        Vehicle vehicle = vehicleService.createVehicle(dto);
        return ResponseEntity.ok(vehicle);
    }
}
