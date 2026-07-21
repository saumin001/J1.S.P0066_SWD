package vn.edu.fpt.carshowroom.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum Car {
    AUDI(
            Arrays.asList(Color.WHITE, Color.YELLOW, Color.ORANGE),
            Arrays.asList(5500, 3000, 4500),
            Arrays.asList(Day.FRIDAY, Day.SUNDAY, Day.MONDAY)),
    MERCEDES(
            Arrays.asList(Color.GREEN, Color.BLUE, Color.PURPLE),
            Arrays.asList(5000, 6000, 8500),
            Arrays.asList(Day.TUESDAY, Day.SATURDAY, Day.WEDNESDAY)),
    BMW(
            Arrays.asList(Color.PINK, Color.RED, Color.BROWN),
            Arrays.asList(2500, 3000, 3500),
            Arrays.asList(Day.MONDAY, Day.SUNDAY, Day.THURSDAY));

    private final List<Color> colors;
    private final List<Integer> prices;
    private final List<Day> daySells;

    Car(List<Color> colors, List<Integer> prices, List<Day> daySells) {
        this.colors = Collections.unmodifiableList(colors);
        this.prices = Collections.unmodifiableList(prices);
        this.daySells = Collections.unmodifiableList(daySells);
    }

    public List<Integer> getPrices() {
        return prices;
    }

    public List<Color> getColors() {
        return colors;
    }

    public List<Day> getDaySells() {
        return daySells;
    }

    public static Car getCar(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim().toUpperCase();
        return Arrays.stream(values())
                .filter(car -> car.name().equals(normalized))
                .findFirst()
                .orElse(null);
    }
}
