package vn.edu.fpt.carshowroom.model;

public final class CustomerRequest {
    private final Car car;
    private final Color color;
    private final Day day;
    private final String price;

    public CustomerRequest(Car car, Color color, Day day, String price) {
        this.car = car;
        this.color = color;
        this.day = day;
        this.price = price;
    }

    public Car getCar() {
        return car;
    }

    public Color getColor() {
        return color;
    }

    public Day getDay() {
        return day;
    }

    public String getPrice() {
        return price;
    }
}
