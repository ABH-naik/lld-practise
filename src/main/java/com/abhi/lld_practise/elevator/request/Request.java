package com.abhi.lld_practise.elevator.request;

public abstract class Request {

    protected int floor;

    public Request(int floor) {
        this.floor = floor;
    }
    public int getFloor()
    {
        return floor;
    }
}
