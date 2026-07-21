package vn.edu.fpt.carshowroom.model;

import java.util.Arrays;

public enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    public static Day getDay(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim().toUpperCase();
        return Arrays.stream(values())
                .filter(day -> day.name().equals(normalized))
                .findFirst()
                .orElse(null);
    }
}
