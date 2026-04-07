package com.abhi.lld_practise.parkinglot;

import com.abhi.lld_practise.parkinglot.model.*;
import com.abhi.lld_practise.parkinglot.service.ParkingService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ParkingLotApplication {
    public static void main(String[] args) {
        // Create slots
        List<ParkingSlot> slots = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            slots.add(new ParkingSlot("C" + i, SlotType.CAR));
        }

        // Create floor
        ParkingFloor floor = new ParkingFloor("F1", slots);

        // Create parking lot
        ParkingLot parkingLot = new ParkingLot(List.of(floor));

        // Create service
        ParkingService parkingService = new ParkingService(parkingLot);

        // Multithreading simulation
        Runnable task = () -> {
            Vehicle vehicle = new Vehicle(
                    UUID.randomUUID().toString(),
                    VehicleType.CAR
            );

            try {
                Ticket ticket = parkingService.parkVehicle(vehicle);

                System.out.println(Thread.currentThread().getName() +
                        " parked vehicle: " + vehicle.getVehicleNumber());

                // simulate some parking time
                Thread.sleep(1000);

                double price = parkingService.unparkVehicle(ticket);

                System.out.println(Thread.currentThread().getName() +
                        " unparked vehicle. Price: " + price);

            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName() +
                        " failed: No slot available");
            }
        };

        // Start multiple threads
        for (int i = 0; i < 6; i++) {
            new Thread(task).start();
        }
    }
    }

