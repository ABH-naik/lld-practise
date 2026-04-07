package com.abhi.lld_practise.parkinglot.model;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingSlot {

    private String slotId;
    private SlotType slotType;
    private boolean isOccupied;
    private Vehicle vehicle;
    private Lock lock=new ReentrantLock();

    public ParkingSlot(String slotId, SlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.isOccupied = false;
    }

    public boolean assignVehicle(Vehicle vehicle)
    {
        if(lock.tryLock())
        {
            try{
                if(!isOccupied && canFitVehicle(vehicle))
                {
                    this.vehicle=vehicle;
                    this.isOccupied=true;
                    return true;
                }}finally{
                    lock.unlock();
                }
            }
            return false;
        }

        public void removeVehicle()
        {
            lock.lock();
            try{
                this.vehicle=null;
                this.isOccupied=false;
            }finally{
                lock.unlock();
            }
        }
        public boolean isAvailable()
        {
            return !isOccupied;
        }
        public boolean canFitVehicle(Vehicle vehicle)
        {
            return slotType.name().equalsIgnoreCase(vehicle.getVehicleType().name());
        }
        public String getSlotId()
        {
            return slotId;
        }
    }

