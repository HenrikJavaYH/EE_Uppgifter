package org.HenrikJavaYH.uppgifter.uppgift5;

import javax.validation.constraints.NotBlank;

public class Uppgift5 {
    static class Person {
        @NotBlank
        private String name;

        public Person(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Person p = new Person("Henrik");
        System.out.println("Personens namn: " + p.getName());

        // ANALYS:
        // Importen kommer från javax.validation (äldre JavaEE).
        // Nyare versioner använder jakarta.validation.
    }
}
