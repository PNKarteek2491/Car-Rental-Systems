package com.service;

import java.time.LocalDate;
import java.util.Collection;
import java.util.LinkedHashMap;
import com.model.Car;
import com.model.Customer;
import com.model.Rental;

public class CarRentalService {
    private LinkedHashMap<String, Customer> customers = new LinkedHashMap<>();
    private LinkedHashMap<String, Car> cars = new LinkedHashMap<>();
    private LinkedHashMap<String, Rental> rentals = new LinkedHashMap<>();

    public void addCustomer(String id, String name) {
        if (customers.containsKey(id)) {
            System.out.println("Customer already exists!");
        } else {
            Customer customer = new Customer(id, name);
            customers.put(id, customer);
            System.out.println("Customer added successfully: " + customer);
        }
    }

    public void addCar(String carId, String model, double rate) {
        if (cars.containsKey(carId)) {
            System.out.println("Car ID already exists!");
        } else {
            Car car = new Car(carId, model, rate);
            cars.put(carId, car);
            System.out.println("Car added successfully: " + car);
        }
    }

    public void rentCar(String rentalId, String custId, String carId, LocalDate start, LocalDate end) {
        if (!customers.containsKey(custId)) {
            System.out.println("Customer not found!");
            return;
        }
        if (!cars.containsKey(carId)) {
            System.out.println("Car not found!");
            return;
        }

        Car car = cars.get(carId);
        if (!car.isAvailable()) {
            System.out.println("Car is already rented!");
            return;
        }

        Rental rental = new Rental(rentalId, customers.get(custId), car, start, end);
        rentals.put(rentalId, rental);
        car.setAvailable(false);
        System.out.println("Car rented successfully! Details: " + rental);
    }

    public void returnCar(String rentalId) {
        if (!rentals.containsKey(rentalId)) {
            System.out.println("Invalid rental ID!");
            return;
        }

        Rental rental = rentals.get(rentalId);
        rental.getCar().setAvailable(true);
        System.out.println("Car returned successfully. Total bill: ₹" + rental.getTotalCost());
        rentals.remove(rentalId);
    }

    public void viewAvailableCars() {
        Collection<Car> allCars = cars.values();
        System.out.println("\nAvailable Cars:");
        for (Car c : allCars) {
            if (c.isAvailable()) {
                System.out.println(c);
            }
        }
    }

    public void viewAllRentals() {
        System.out.println("\nCurrent Rentals:");
        for (Rental r : rentals.values()) {
            System.out.println(r);
        }
    }
}