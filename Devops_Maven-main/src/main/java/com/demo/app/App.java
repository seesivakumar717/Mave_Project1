package com.demo.app;

/**
 * Entry point of the demo application.
 * Running the packaged JAR will print a few calculator results.
 */
public class App {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("=== Maven + Jenkins Demo App ===");
        System.out.println("5 + 3 = " + calculator.add(5, 3));
        System.out.println("5 - 3 = " + calculator.subtract(5, 3));
        System.out.println("5 * 3 = " + calculator.multiply(5, 3));
        System.out.println("6 / 3 = " + calculator.divide(6, 3));
        System.out.println("Is 4 even? " + calculator.isEven(4));
        System.out.println("Build successful. Ready for Jenkins pipeline!");
    }
}
