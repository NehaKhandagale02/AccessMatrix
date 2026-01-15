package com.access.vehicle.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Resident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String firstName;

    private String lastName;

    private String flatNo;

    private long mobileNO;

    private String email;

    @Enumerated(EnumType.STRING)
    private ResidentType residentType;

    //one to many mapping with vehicles
    //vehicleList - ArrayList , one Resident many vehicles
    @OneToMany(mappedBy = "resident", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Vehicle> vehicleList;

    //one to many mapping with visitors
    //visitorList - ArrayList , one Resident - many visitors

    @OneToMany(mappedBy = "resident", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Visitors> visitorsList;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFlatNo() {
        return flatNo;
    }

    public void setFlatNo(String flatNo) {
        this.flatNo = flatNo;
    }

    public long getMobileNO() {
        return mobileNO;
    }

    public void setMobileNO(long mobileNO) {
        this.mobileNO = mobileNO;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ResidentType getResidentType() {
        return residentType;
    }

    public void setResidentType(ResidentType residentType) {
        this.residentType = residentType;
    }

    public List<Vehicle> getVehicleList() {
        return vehicleList;
    }

    public void setVehicleList(List<Vehicle> vehicleList) {
        this.vehicleList = vehicleList;
    }

    public List<Visitors> getVisitorsList() {
        return visitorsList;
    }

    public void setVisitorsList(List<Visitors> visitorsList) {
        this.visitorsList = visitorsList;
    }

    @Override
    public String toString() {
        return "Resident{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", flatNo='" + flatNo + '\'' +
                ", mobileNO=" + mobileNO +
                ", email='" + email + '\'' +
                ", residentType=" + residentType +
                //", vehicleList=" + vehicleList +
                //", visitorsList=" + visitorsList +
                '}';
    }
}
