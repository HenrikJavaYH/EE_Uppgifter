package org.HenrikJavaYH.uppgifter.uppgift7;

public class Uppgift7 {
    public static void main(String[] args) {

        int number = 2;
        String text = "";

        switch (number) {
            case 1:
                text = "One";
                break;
            case 2:
                text = "Two";
                break;
            default:
                text = "Unknown";
        }
        System.out.println("switch: " + text);

        String result = switch (number) {
            case 1 -> "One";
            case 2 -> "Two";
            default -> "Unknown";
        };
        System.out.println("Enhanced switch: " + result);
    }
}
