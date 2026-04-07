# Parking Lot System (Java)

## Overview
This project implements a Parking Lot system using Low-Level Design principles with Java.

## Features
- Vehicle parking
- Ticket generation
- Pricing calculation
- Thread-safe slot allocation

## Design
- ParkingLot → contains floors
- ParkingFloor → manages slots
- ParkingSlot → handles locking and allocation
- ParkingService → orchestrates operations

## Concurrency
Used ReentrantLock at slot level to prevent race conditions.

## How to Run
Run ParkingLotApp.java