package org.HenrikJavaYH.uppgifter.uppgift4;

import java.util.List;

public class Uppgift4 {
    public static void main(String[] args) {

        List<String> names = List.of("Alice", "Bob", "Charlie");
        System.out.println("Names: " + names);

        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };
        System.out.println("Day: " + result);
    }
}
