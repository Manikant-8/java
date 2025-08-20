package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to My Sample Maven App! Picture abhi bakhi hai mere dost");
        Calculator calc = new Calculator();
        int result = calc.add(500, 100);
        System.out.println("500 + 100 = " + result);
        int n=1,i,fact;
        while(n<=10)
            {
                i=1;
                fact=1;
                while(i<=n)
                    {
                        fact=fact*i;
                        i++;
                    }
                System.out.println("fact of"+fact);
                n++;
            }
                 
    }
}
