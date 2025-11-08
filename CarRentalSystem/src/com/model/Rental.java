package com.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private String rentalId;
    private Customer customer;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;

    public Rental(String rentalId, Customer customer, Car car, LocalDate startDate, LocalDate endDate) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = calculateTotalCost();
    }

    private double calculateTotalCost() {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        return days * car.getDailyRate();
    }

    public double getTotalCost() { return totalCost; }
    public Car getCar() { return car; }

    @Override
    public String toString() {
        return "Rental [rentalId=" + rentalId + ", customer=" + customer + ", car=" + car.getModel() + 
               ", startDate=" + startDate + ", endDate=" + endDate + ", totalCost=" + totalCost + "]";
    }
}