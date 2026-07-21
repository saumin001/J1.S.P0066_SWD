package vn.edu.fpt.carshowroom.view;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;
import vn.edu.fpt.carshowroom.model.Car;
import vn.edu.fpt.carshowroom.model.Color;
import vn.edu.fpt.carshowroom.model.CustomerRequest;
import vn.edu.fpt.carshowroom.model.Day;

public class ConsoleView implements ShowroomView {
    private final Scanner scanner;
    private final PrintStream out;

    public ConsoleView(InputStream input, PrintStream out) {
        this.scanner = new Scanner(input);
        this.out = out;
    }

    @Override
    public CustomerRequest readRequest() {
        out.println("=== CAR SHOWROOM ===");
        String carName = prompt("Car (AUDI/MERCEDES/BMW): ");
        String colorName = prompt("Color (or NO COLOR): ");
        String price = prompt("Price ($): ");
        String dayName = prompt("Day: ");
        return new CustomerRequest(
                Car.getCar(carName),
                Color.getColor(colorName),
                Day.getDay(dayName),
                price);
    }

    @Override
    public void showRequest(CustomerRequest request) {
        out.println("\nCustomer request:");
        out.println("Car   : " + display(request.getCar()));
        out.println("Color : " + display(request.getColor()));
        out.println("Price : $" + request.getPrice());
        out.println("Day   : " + display(request.getDay()));
    }

    @Override
    public void showSuccess(String message) {
        out.println("MATCHED: " + message);
    }

    @Override
    public void showError(String message) {
        out.println("NOT MATCHED: " + message);
    }

    private String prompt(String message) {
        out.print(message);
        return scanner.nextLine();
    }

    private String display(Object value) {
        return value == null ? "INVALID" : value.toString();
    }
}
