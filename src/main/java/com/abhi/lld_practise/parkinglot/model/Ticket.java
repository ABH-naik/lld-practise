package com.abhi.lld_practise.parkinglot.model;

import java.time.LocalDateTime;

public class Ticket {

    private String ticketId;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private boolean isPaid;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSlot parkingSlot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.entryTime = LocalDateTime.now();
        this.isPaid = false;
    }
    public String getTicketId()
    {
        return ticketId;
    }
    public Vehicle getVehicle()
    {
        return vehicle;
    }
    public ParkingSlot getParkingSlot()
    {
        return parkingSlot;
    }
    public LocalDateTime getEntryTime()
    {
        return entryTime;
    }
    public LocalDateTime getExitTime()
    {
        return exitTime;
    }
    public void markPaid()
    {
        this.isPaid=true;
    }
    public boolean isPaid()
    {
        return isPaid;
    }
    public void markExit()
    {
        this.exitTime=LocalDateTime.now();
    }

}
