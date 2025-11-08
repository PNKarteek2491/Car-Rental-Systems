package com.view;

import java.time.LocalDate;
import java.util.Scanner;
import com.service.CarRentalService;

public class CarRentalManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarRentalService service = new CarRentalService();

        while (true) {
            System.out.println("\n================ CAR RENTAL MANAGEMENT SYSTEM ================");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Car");
            System.out.println("3. Rent Car");
            System.out.println("4. Return Car");
            System.out.println("5. View Available Cars");
            System.out.println("6. View All Rentals");
            System.out.println("7. Exit");
            System.out.println("==============================================================");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    String id = sc.next();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.next();
                    service.addCustomer(id, name);
                    break;

                case 2:
                    System.out.print("Enter Car ID: ");
                    String carId = sc.next();
                    System.out.print("Enter Model: ");
                    String model = sc.next();
                    System.out.print("Enter Daily Rate: ");
                    double rate = sc.nextDouble();
                    service.addCar(carId, model, rate);
                    break;

                case 3:
                    System.out.print("Enter Rental ID: ");
                    String rentalId = sc.next();
                    System.out.print("Enter Customer ID: ");
                    String custId = sc.next();
                    System.out.print("Enter Car ID: ");
                    String rentCarId = sc.next();
                    System.out.print("Enter Start Date (yyyy-mm-dd): ");
                    LocalDate start = LocalDate.parse(sc.next());
                    System.out.print("Enter End Date (yyyy-mm-dd): ");
                    LocalDate end = LocalDate.parse(sc.next());
                    service.rentCar(rentalId, custId, rentCarId, start, end);
                    break;

                case 4:
                    System.out.print("Enter Rental ID to return: ");
                    String rId = sc.next();
                    service.returnCar(rId);
                    break;

                case 5:
                    service.viewAvailableCars();
                    break;

                case 6:
                    service.viewAllRentals();
                    break;

                case 7:
                    System.out.println("Exiting System... Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}