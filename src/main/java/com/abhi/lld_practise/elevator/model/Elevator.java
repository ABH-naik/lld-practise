package com.abhi.lld_practise.elevator.model;

import java.util.Collections;
import java.util.PriorityQueue;

public class Elevator {
    private int id;
    private Direction direction;
    private ElevatorState elevatorState;
    private int currentFloor;
    private PriorityQueue<Integer> upRequest;
    private PriorityQueue<Integer> downRequest;
    private int currentLoad;
    private int maxCapacity;

    public Elevator(int id, int maxCapacity) {
        this.id = id;
        this.direction = Direction.IDLE;
        this.elevatorState = ElevatorState.IDLE;
        this.currentFloor = 0; // Assuming ground floor as starting point
        this.upRequest = new PriorityQueue<>();
        this.downRequest = new PriorityQueue<>(Collections.reverseOrder()); // Max-heap for down requests
        this.currentLoad = 0;
        this.maxCapacity = maxCapacity;
    }

        public int getCurentFloor() {
            return currentFloor;
        }
        public Direction getDirection()
        {
            return direction;
        }
        public ElevatorState getElevatorState()
        {
            return elevatorState;
        }
        //------------REQUEST HANDLING----------------

    public void addRequest(int floor)
    {
        if(floor==currentFloor)
        {
            openDoor();
            return;
        }
        if(floor>currentFloor)
        {
            upRequest.offer(floor);
        } else
        {
            downRequest.offer(floor);
        }
    }
    //------------Processing--------------
    public void processRequest()
    {
        if(isOverloaded())
        {
            System.out.println("Elevator "+id+" is overloaded. Cannot process requests.");
            return;
        }

        //process Up
        while(!upRequest.isEmpty())
        {
            direction=Direction.UP;
            elevatorState=ElevatorState.MOVING;
            int nextFloor = upRequest.poll();
            moveToFloor(nextFloor);
        }
        //process down
        while(!downRequest.isEmpty())
        {
            direction=Direction.DOWN;
            elevatorState=ElevatorState.MOVING;
            int nextFloor = downRequest.poll();
            moveToFloor(nextFloor);
        }
        direction=Direction.IDLE;
        elevatorState=ElevatorState.IDLE;
    }
    private void moveToFloor(int floor)
    {
        System.out.println("Elevator "+id+" moving from floor "+currentFloor+" to floor "+floor);
        currentFloor=floor;
        openDoor();
        closeDoor();
    }
    private void openDoor()
    {
        System.out.println("Elevator "+id+" opening doors at floor "+currentFloor);
        elevatorState=ElevatorState.DOORS_OPEN;
    }
    private void closeDoor()
    {
        System.out.println("Elevator "+id+" closing doors at floor "+currentFloor);
        elevatorState=ElevatorState.IDLE;
    }

    //-----Safety
    public boolean isOverloaded()
    {
        return currentLoad>maxCapacity;
    }
  public void addPeople(int count)
  {
      currentLoad+=count;
  }


}
