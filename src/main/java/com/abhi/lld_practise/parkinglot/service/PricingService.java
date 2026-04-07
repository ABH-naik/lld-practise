package com.abhi.lld_practise.parkinglot.service;

import com.abhi.lld_practise.parkinglot.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class PricingService {

    public double calculatePrice(Ticket ticket)
    {
        long hours= Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours()+1;
        return hours*10;
    }
}
