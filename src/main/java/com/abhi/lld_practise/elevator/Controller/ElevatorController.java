package com.abhi.lld_practise.elevator.Controller;

import com.abhi.lld_practise.elevator.model.Direction;
import com.abhi.lld_practise.elevator.model.Elevator;
import com.abhi.lld_practise.elevator.request.ExternalRequest;

import java.util.List;

public class ElevatorController {

    private List<Elevator> elevators;
    public ElevatorController(List<Elevator> elevators)
    {
        this.elevators = elevators;
    }

    public void handleExternalRequest(ExternalRequest request) {

        Elevator bestElevator = findBestElevator(request);
        System.out.println("Best Elevator for request at floor " + request.getFloor() + " going " + request.getDirection() + " is Elevator " + request.getFloor());
        bestElevator.addRequest(request.getFloor());
        bestElevator.processRequest();
    }

        private Elevator findBestElevator (ExternalRequest request)

        {

            Elevator bestElevator = null;
            int minDistance = Integer.MAX_VALUE;

            for (Elevator elevator : elevators) {
                if (isSameDirection(elevator, request)) {
                    int distance = Math.abs(elevator.getCurentFloor() - request.getFloor());
                    if (distance < minDistance) {
                        minDistance = distance;
                        bestElevator = elevator;
                    }
                }
            }
            if (bestElevator == null) {
                for (Elevator elevator : elevators) {
                    if (elevator.getDirection() == Direction.IDLE) {
                        int distance = Math.abs(elevator.getCurentFloor() - request.getFloor());
                        if (distance < minDistance) {
                            minDistance = distance;
                            bestElevator = elevator;
                        }
                    }
                }

            }
            //3.Fallback nearest
            if (bestElevator == null) {
                for (Elevator elevator : elevators) {
                    int distance = Math.abs(elevator.getCurentFloor() - request.getFloor());
                    if (distance < minDistance) {
                        minDistance = distance;
                        bestElevator = elevator;
                    }
                }
            }
            return bestElevator;
        }
        private boolean isSameDirection(Elevator elevator, ExternalRequest request) {
            return (elevator.getDirection() == Direction.UP && request.getDirection() == Direction.UP) ||
                    (elevator.getDirection() == Direction.DOWN && request.getDirection() == Direction.DOWN);
        }
    }


