package collection.map;

import java.util.EnumMap;

public class EnumMapApp {
    enum Level {
        FREE,
        STANDART,
        PREMIUM,
        VIP
    }

    public static void main(String[] args) {
        EnumMap<Level, String> level = new EnumMap<>(Level.class);
    }
}
