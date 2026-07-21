package vn.edu.fpt.carshowroom.service;

import vn.edu.fpt.carshowroom.exception.ExceptionCar;
import vn.edu.fpt.carshowroom.model.Car;
import vn.edu.fpt.carshowroom.model.Color;
import vn.edu.fpt.carshowroom.model.Day;

public interface CarChecker {
    Car checkCar(Car car, String color, Day day, String price) throws ExceptionCar;

    default Car checkCar(Car car, Color color, Day day, String price) throws ExceptionCar {
        return checkCar(car, color == null ? null : color.name(), day, price);
    }
}
