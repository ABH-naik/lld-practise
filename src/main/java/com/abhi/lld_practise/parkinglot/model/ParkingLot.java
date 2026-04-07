package com.abhi.lld_practise.parkinglot.model;

import java.util.List;

public class ParkingLot {

    private List<ParkingFloor> parkingFloors;

    public ParkingLot(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }
    public List<ParkingFloor> getParkingFloors()
    {
        return parkingFloors;
    }


}
