package com.access.vehicle.serviceImpl;

import com.access.vehicle.dtos.ResidentRequestDto;
import com.access.vehicle.dtos.ResidentResponseDto;
import com.access.vehicle.entity.Resident;
import com.access.vehicle.entity.Vehicle;
import com.access.vehicle.repository.ResidentRepository;
import com.access.vehicle.service.ResidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Service
public class ResidentServiceImpl implements ResidentService {

    @Autowired
    private ResidentRepository residentRepository;

    @Override
    public Resident saveResident(ResidentRequestDto residentdto) {

        Resident resident = Resident.builder()
                .firstName(residentdto.getFirstName())
                .lastName(residentdto.getLastName())
                .email(residentdto.getEmail())
                .flatNo(residentdto.getFlatNo())
                .mobileNO(residentdto.getMobileNO())
                .residentType(residentdto.getResidentType())
                .build();

        List<Vehicle> vehicles = residentdto.getVehicleList();

        for (Vehicle v : vehicles) {
            v.setResident(resident);
        }
        resident.setVehicleList(vehicles);

        Resident resident1 = residentRepository.save(resident);
        return resident1;


    }

    //get All residents
    @Override
    @Transactional(readOnly = true)

    public List<ResidentResponseDto> getAllResidents() {
        // // Fetch all residents from DB
        List<Resident> residents = residentRepository.findAll();

        return residents.stream().map(resident -> ResidentResponseDto.builder()
                        .firstName(resident.getFirstName())
                        .lastName(resident.getLastName())
                        .flatNo(resident.getFlatNo())
                        .mobileNO(resident.getMobileNO())
                        .email(resident.getEmail())
                        .residentType(resident.getResidentType())
                        .vehicles(resident.getVehicleList())
                        .build())
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resident> getResidentByName(String fName, String lName) {
        // return list from repository
        return residentRepository.getResidentByName(fName, lName);
    }



}








