package application;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrasilTaxService;
import model.services.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Enter rental data");
        System.out.print("Vehicle model: ");
        String model = sc.nextLine();

        System.out.print("Car removal (dd/MM/yyyy HH:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);

        System.out.print("Return of the car (dd/MM/yyyy HH:mm): ");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);

        System.out.println();
        System.out.println("Enter per hour price");
        double priceHour = sc.nextDouble();

        System.out.println("Enter per day price");
        double priceDay = sc.nextDouble();

        CarRental carRental = new CarRental(start, finish, new Vehicle(model));
        RentalService rentalService = new RentalService(priceHour, priceDay, new BrasilTaxService());
        rentalService.processInvoice(carRental);

        System.out.println("INVOICE");
        System.out.println("Basic payment: " + String.format("%.2f", carRental.getInvoice().getBasicPayment()));
        System.out.println("Tax: " + String.format("%.2f", carRental.getInvoice().getTax()));
        System.out.print("Total payment: " + String.format("%.2f", carRental.getInvoice().totalPayment()));

        sc.close();
    }
}