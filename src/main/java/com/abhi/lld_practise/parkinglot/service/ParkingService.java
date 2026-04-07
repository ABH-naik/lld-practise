package com.abhi.lld_practise.parkinglot.service;

import com.abhi.lld_practise.parkinglot.model.*;

import java.util.Optional;
import java.util.UUID;

public class ParkingService {

    private ParkingLot parkingLot;

    public ParkingService(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public Ticket parkVehicle(Vehicle vehicle)
    {
        System.out.println("Trying to park: " + vehicle.getVehicleNumber());
        for(ParkingFloor floor: parkingLot.getParkingFloors())
        {
          Optional<ParkingSlot> slotOpt= floor.getAndLockSlot(vehicle);
          if(slotOpt.isPresent())
          {
            ParkingSlot slot=  slotOpt.get();
            System.out.println("Allocated slot: " + slot.getSlotId());
            return new Ticket(UUID.randomUUID().toString(),vehicle,slot);
          }

        }
        throw new RuntimeException("No slot available for vehicle: " + vehicle.getVehicleNumber());
    }

    public double unparkVehicle(Ticket ticket)
    {
        ticket.markExit();
        double price= new PricingService().calculatePrice(ticket);
        ticket.getParkingSlot().removeVehicle();
        System.out.println("Unparked vehicle: " + ticket.getVehicle().getVehicleNumber() + ", Price: " + price);
        ticket.markPaid();
        return price;
    }
}
