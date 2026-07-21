package vn.edu.fpt.carshowroom.controller;

import vn.edu.fpt.carshowroom.exception.ExceptionCar;
import vn.edu.fpt.carshowroom.model.Car;
import vn.edu.fpt.carshowroom.model.CustomerRequest;
import vn.edu.fpt.carshowroom.service.CarChecker;
import vn.edu.fpt.carshowroom.view.ShowroomView;

public class ShowroomController {
    private final ShowroomView view;
    private final CarChecker checker;

    public ShowroomController(ShowroomView view, CarChecker checker) {
        this.view = view;
        this.checker = checker;
    }

    public void run() {
        CustomerRequest request = view.readRequest();
        view.showRequest(request);
        try {
            Car matchedCar = checker.checkCar(
                    request.getCar(), request.getColor(), request.getDay(), request.getPrice());
            view.showSuccess(matchedCar + " matches the customer's request.");
        } catch (ExceptionCar exception) {
            view.showError(exception.getMessage());
        }
    }
}
