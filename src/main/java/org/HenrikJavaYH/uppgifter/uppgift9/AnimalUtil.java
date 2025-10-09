package org.HenrikJavaYH.uppgifter.uppgift9;

public class AnimalUtil {
    public static void checkType(IAnimal animal) {
        if (animal instanceof IMammal) {
            System.out.println("This is a mammal!");
        } else if (animal instanceof IReptile) {
            System.out.println("This is a reptile!");
        } else {
            System.out.println("Unknown animal type.");
        }
    }

    public static void main(String[] args) {
        checkType(new Dog());
        checkType(new Snake());
    }
}
