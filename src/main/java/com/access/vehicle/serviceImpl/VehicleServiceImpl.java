package com.access.vehicle.serviceImpl;

import com.access.vehicle.dtos.VehicleRequestDto;
import com.access.vehicle.entity.Resident;
import com.access.vehicle.entity.Vehicle;
import com.access.vehicle.repository.ResidentRepository;
import com.access.vehicle.repository.VehicleRepository;
import com.access.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ResidentRepository residentRepository;

    @Override
    public Vehicle createVehicle(VehicleRequestDto dto) {

        // 1️⃣ Registration number validation
        if (dto.getRegistrationNumber() == null ||
                dto.getRegistrationNumber().trim().isEmpty()) {
            throw new RuntimeException("Vehicle registration number cannot be empty");
        }

        // 2️⃣ Resident must exist
        Resident resident = residentRepository.findById(dto.getResidentId())
                .orElseThrow(() -> new RuntimeException("Resident not found"));

        // 3️⃣ Create vehicle
        Vehicle vehicle = new Vehicle();
        vehicle.setRegistrationNumber(dto.getRegistrationNumber());
        vehicle.setVName(dto.getVName());
        vehicle.setColor(dto.getColor());
        vehicle.setType(dto.getType());
        vehicle.setVehicleActive(true);
        vehicle.setResident(resident);
        vehicle.setAssociationActivatedAt(LocalDateTime.now());
        vehicle.setAssociationDeactivatedAt(null);


        // 4️⃣ Save vehicle
        return vehicleRepository.save(vehicle);
    }
}
