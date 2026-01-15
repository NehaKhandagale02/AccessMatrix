package com.access.vehicle.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Visitors {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    private String visitorName;

    private String vehicleName;

    private String vehicleRegistrationNumber;

    private String visitPurpose;

    private LocalDateTime timeIn;

    private LocalDateTime timeOut;

    private long phoneNumber;

    private boolean isActiveVisitor;


    @Enumerated(EnumType.STRING)
    private VisitorType visitorType;

    //many to one-mapping with resident - many visitor - one resident
    //@ManyToOne(fetch = FetchType.LAZY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resident_id")
    private Resident resident;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getVehicleRegistrationNumber() {
        return vehicleRegistrationNumber;
    }

    public void setVehicleRegistrationNumber(String vehicleRegistrationNumber) {
       this. vehicleRegistrationNumber = vehicleRegistrationNumber;
    }

    public String getVisitPurpose() {
        return visitPurpose;
    }

    public void setVisitPurpose(String visitPurpose) {
        this.visitPurpose = visitPurpose;
    }

    public LocalDateTime getTimeIn() {
        return timeIn;
    }

    public void setTimeIn(LocalDateTime timeIn) {
        this.timeIn = timeIn;
    }

    public LocalDateTime getTimeOut() {
        return timeOut;
    }

    public void setTimeOut(LocalDateTime timeOut) {
        this.timeOut = timeOut;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isActiveVisitor() {
        return isActiveVisitor;
    }

    public void setActiveVisitor(boolean activeVisitor) {
        isActiveVisitor = activeVisitor;
    }

    public VisitorType getVisitorType() {
        return visitorType;
    }

    public void setVisitorType(VisitorType visitorType) {
        this.visitorType = visitorType;
    }

    public Resident getResident() {
        return resident;
    }

    public void setResident(Resident resident) {
        this.resident = resident;
    }

    @Override
    public String toString() {
        return "Visitors{" +
                "id=" + id +
                ", visitorName='" + visitorName + '\'' +
                ", vehicleName='" + vehicleName + '\'' +
                ", vehicleRegistrationNumber='" + vehicleRegistrationNumber + '\'' +
                ", visitPurpose='" + visitPurpose + '\'' +
                ", timeIn=" + timeIn +
                ", timeOut=" + timeOut +
                ", phoneNumber=" + phoneNumber +
                ", isActiveVisitor=" + isActiveVisitor +
                ", visitorType=" + visitorType +
               // ", resident=" + resident +

                '}';
    }
}
