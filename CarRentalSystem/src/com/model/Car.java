package com.model;

public class Car {
    private String carId;
    private String model;
    private double dailyRate;
    private boolean available;

    public Car(String carId, String model, double dailyRate) {
        this.carId = carId;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    public String getCarId() { return carId; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Car [carId=" + carId + ", model=" + model + ", dailyRate=" + dailyRate + ", available=" + available + "]";
    }
}