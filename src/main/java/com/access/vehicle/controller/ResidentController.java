package com.access.vehicle.controller;

import com.access.vehicle.dtos.ResidentRequestDto;
import com.access.vehicle.dtos.ResidentResponseDto;
import com.access.vehicle.entity.Resident;
import com.access.vehicle.service.ResidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resident")
@Tag(name = "Resident Controller API'S")
public class ResidentController {

    @Autowired
    private ResidentService residentService;

    @PostMapping("/save")
    @Operation(summary = "Save Resident with vehicle")
    public ResponseEntity<Resident> saveResident(@RequestBody ResidentRequestDto residentdto){
         Resident saveResident = residentService.saveResident(residentdto);
         return new ResponseEntity<>(saveResident, HttpStatus.CREATED);
    }


    @GetMapping("/all")
    @Operation(summary = "Get all residents",description = "Returns list of residents along with their associated vehicles")
    public ResponseEntity<List<ResidentResponseDto>> getAllResidents(){
        List<ResidentResponseDto> residents = residentService.getAllResidents();
        return new ResponseEntity<>(residents, HttpStatus.OK);
    }


    @GetMapping("/search")
    @Operation(summary = "Search resident by first name, last name, or both",
      description = "Fetch resident details using first name, last name, or both with input validation.")

    public ResponseEntity<?> searchResident(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {

        // both empty
        if ((firstName == null || firstName.isBlank()) &&
                (lastName == null || lastName.isBlank())) {
            return ResponseEntity.badRequest()
                    .body("Please provide firstName or lastName");
        }

        // numeric validation
        if ((firstName != null && firstName.matches(".*\\d.*")) ||
                (lastName != null && lastName.matches(".*\\d.*"))) {
            return ResponseEntity.badRequest()
                    .body("Numeric values are not allowed in names");
        }

        List<Resident> residents =
                residentService.getResidentByName(firstName, lastName);

        if (residents.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Resident not found with given input");
        }

        return ResponseEntity.ok(residents);
    }







}
