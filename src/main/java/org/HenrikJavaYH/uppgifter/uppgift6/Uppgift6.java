package org.HenrikJavaYH.uppgifter.uppgift6;

public class Uppgift6 {
    // Record-klass
    public record Student(String name) {}

    public static void main(String[] args) {
        Student student = new Student("Henrik");
        System.out.println("Student name: " + student.name());
        System.out.println("Student toString(): " + student);

        //Bara getters i klassen, ej setters
    }
}
