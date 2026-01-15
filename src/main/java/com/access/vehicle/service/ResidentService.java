package com.access.vehicle.service;

import com.access.vehicle.dtos.ResidentRequestDto;
import com.access.vehicle.dtos.ResidentResponseDto;
import com.access.vehicle.entity.Resident;

import java.util.List;

public interface ResidentService {

    Resident saveResident(ResidentRequestDto resident);

    //Resident getAllResident(ResidentResponseDto resident);
    List<ResidentResponseDto> getAllResidents();

    //get resident details by name
    List<Resident> getResidentByName(String fName, String lName);



}
