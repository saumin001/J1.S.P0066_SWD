package vn.edu.fpt.carshowroom;

import vn.edu.fpt.carshowroom.controller.ShowroomController;
import vn.edu.fpt.carshowroom.model.Car;
import vn.edu.fpt.carshowroom.service.CarChecker;
import vn.edu.fpt.carshowroom.service.ShowroomService;
import vn.edu.fpt.carshowroom.view.ConsoleView;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView(System.in, System.out);
        CarChecker checker = new ShowroomService();
        ShowroomController controller = new ShowroomController(view, checker);
        controller.run();
    }
}
