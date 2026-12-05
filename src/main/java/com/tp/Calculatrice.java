package com.tp;

public class Calculatrice {

    public int addition(int a, int b) {
        return a + b;
    }

    public int soustraction(int a, int b) {
        return a - b;
    }

    public double division(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Calculatrice c = new Calculatrice();
        System.out.println("5 + 3 = " + c.addition(5, 3));
        System.out.println("5 - 3 = " + c.soustraction(5, 3));
        System.out.println("6 / 3 = " + c.division(6, 3));
    }
}