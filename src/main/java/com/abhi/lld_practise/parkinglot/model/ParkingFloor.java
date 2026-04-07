package com.abhi.lld_practise.parkinglot.model;

import java.util.List;
import java.util.Optional;

public class ParkingFloor {

    private String floorId;
    private List<ParkingSlot> slots;

    public ParkingFloor(String floorId, List<ParkingSlot> slots) {
        this.floorId = floorId;
        this.slots = slots;
    }

    //Atomic attempt: find+assign
    public Optional<ParkingSlot> getAndLockSlot(Vehicle vehicle)
    {
        for(ParkingSlot slot:slots)
        {
            if(slot.assignVehicle(vehicle))
            {
                return Optional.of(slot);
            }
        }
        return Optional.empty();
    }



}
