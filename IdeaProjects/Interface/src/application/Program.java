package application;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxService;
import model.services.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        DateTimeFormatter sdf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Enter the rental details: ");
        System.out.print("Model car: ");
        String carModel = sc.nextLine();
        System.out.print("Pickup (dd/MM/yyyy hh:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), sdf);
        System.out.print("Return (dd/MM/yyyy hh:mm): ");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), sdf);

        CarRental carRental = new CarRental(start, finish, new Vehicle(carModel));

        System.out.print("Enter the hourly rate: ");
        double pricePerHour = sc.nextDouble();
        System.out.print("Enter the day: ");
        double pricePerDay = sc.nextDouble();

        RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());
        rentalService.processingInvoice(carRental);

        System.out.println("Invoice: ");
        System.out.println("Payment basic: " + carRental.getInvoice().getBasicPayment());
        System.out.println("Tax: "  +  carRental.getInvoice().getTax());
        System.out.println("Total Payment: " +  carRental.getInvoice().getTotalPayment());
    }
}
