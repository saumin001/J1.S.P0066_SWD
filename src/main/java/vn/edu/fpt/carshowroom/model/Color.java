package vn.edu.fpt.carshowroom.model;

import java.util.Arrays;

public enum Color {
    WHITE, YELLOW, ORANGE,
    GREEN, BLUE, PURPLE,
    PINK, RED, BROWN,
    NO_COLOR;

    public static Color getColor(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim().toUpperCase().replace('-', '_').replace(' ', '_');
        if (normalized.equals("NOCOLOR") || normalized.equals("UNPAINTED")) {
            normalized = "NO_COLOR";
        }
        final String candidate = normalized;
        return Arrays.stream(values())
                .filter(color -> color.name().equals(candidate))
                .findFirst()
                .orElse(null);
    }
}
