package com.ejemplo.demo;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) throws ArithmeticException {
        Calculadora calc = new Calculadora();
        System.out.println("2 + 3 = " + calc.sumar(2, 3));
        System.out.println("5 - 1 = " + calc.restar(5, 1));
        System.out.println("3 * 5 = " + calc.multiplicar(3, 5));
        System.out.println("8 / 2 = " + calc.dividir(8, 2));
        System.out.println("7 / 0 = " + calc.dividir(7, 0));
    }
}
