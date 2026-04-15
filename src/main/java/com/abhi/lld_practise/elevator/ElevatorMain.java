package com.abhi.lld_practise.elevator;

import com.abhi.lld_practise.elevator.Controller.ElevatorController;
import com.abhi.lld_practise.elevator.model.Direction;
import com.abhi.lld_practise.elevator.model.Elevator;
import com.abhi.lld_practise.elevator.request.ExternalRequest;

import java.util.Arrays;
import java.util.List;

public class ElevatorMain {




    public static void main(String[] args) {

        Elevator e1=new Elevator(1,8);
        Elevator e2=new Elevator(2,5);
        Elevator e3=new Elevator(3,10);

        List<Elevator> elevators= Arrays.asList(e1,e2,e3);
        ElevatorController controller=new ElevatorController(elevators);

        controller.handleExternalRequest(new ExternalRequest(5, Direction.UP));
        controller.handleExternalRequest(new ExternalRequest(2, Direction.DOWN));
        controller.handleExternalRequest(new ExternalRequest(8,Direction.UP));


    }
}
