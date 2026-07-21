package vn.edu.fpt.carshowroom.service;

import vn.edu.fpt.carshowroom.exception.ExceptionCar;
import vn.edu.fpt.carshowroom.model.Car;
import vn.edu.fpt.carshowroom.model.Color;
import vn.edu.fpt.carshowroom.model.Day;

public class ShowroomService implements CarChecker {
    private static final int UNPAINTED_DISCOUNT = 100;

    @Override
    public Car checkCar(Car car, String color, Day day, String price) throws ExceptionCar {
        if (car == null) {
            throw new ExceptionCar("Car does not exist.");
        }

        Color requestedColor = Color.getColor(color);
        if (requestedColor == null) {
            throw new ExceptionCar("Color does not exist.");
        }
        if (requestedColor != Color.NO_COLOR && !car.getColors().contains(requestedColor)) {
            throw new ExceptionCar("This color is not available for " + car + ".");
        }

        if (day == null) {
            throw new ExceptionCar("Day does not exist.");
        }
        if (!car.getDaySells().contains(day)) {
            throw new ExceptionCar(car + " is not sold on " + day + ".");
        }

        int customerPrice = parsePrice(price);
        int equivalentPaintedPrice = requestedColor == Color.NO_COLOR
                ? customerPrice + UNPAINTED_DISCOUNT
                : customerPrice;

        boolean priceMatches = car.getPrices().stream()
                .anyMatch(basePrice -> equivalentPaintedPrice >= basePrice);
        if (!priceMatches) {
            int minimum = car.getPrices().stream().min(Integer::compareTo).get();
            int required = requestedColor == Color.NO_COLOR ? minimum - UNPAINTED_DISCOUNT : minimum;
            throw new ExceptionCar("Price is too low. Minimum accepted price is $" + required + ".");
        }
        return car;
    }

    private int parsePrice(String value) throws ExceptionCar {
        try {
            int price = Integer.parseInt(value == null ? "" : value.trim());
            if (price < 0) {
                throw new NumberFormatException();
            }
            return price;
        } catch (NumberFormatException exception) {
            throw new ExceptionCar("Price must be a non-negative whole number.");
        }
    }
}
