package com.access.vehicle.repository;

import com.access.vehicle.dtos.ResidentResponseDto;
import com.access.vehicle.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResidentRepository extends JpaRepository<Resident, Integer> {



    @Query("SELECT r FROM Resident r " +
            "WHERE (:firstName IS NULL OR LOWER(r.firstName) = LOWER(:firstName)) " +
            "AND (:lastName IS NULL OR LOWER(r.lastName) = LOWER(:lastName))")
    List<Resident> getResidentByName(@Param("firstName") String firstName,
                                     @Param("lastName") String lastName);
}
