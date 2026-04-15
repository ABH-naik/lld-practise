package com.abhi.lld_practise.elevator.request;

import com.abhi.lld_practise.elevator.model.Direction;

public class ExternalRequest extends Request{

    private Direction direction;
    public ExternalRequest(int floor,Direction direction) {
        super(floor);
        this.direction = direction;
    }

    public Direction getDirection()
    {
        return direction;
    }

}
