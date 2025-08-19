package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to My Sample Maven App! Picture abhi bakhi hai mere dost");
        Calculator calc = new Calculator();
        int result = calc.add(500, 100);
        System.out.println("500 + 100 = " + result);
    }
}
