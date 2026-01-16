package com.ejemplo.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    void sumar_deberiaSumarCorrectamente() {
        Calculadora calc = new Calculadora();
        int resultado = calc.sumar(2, 3);
        assertEquals(5, resultado, "2 + 3 debería ser 5");
    }

    @Test
    void restar_deberiaRestarCorrectamente() {
        Calculadora calc = new Calculadora();
        int resultado = calc.restar(5, 1);
        assertEquals(4, resultado, "5 - 1 debería ser 4");
    }

    @Test
    void multiplicar_deberiaMultiplicarCorrectamente() {
        Calculadora calc = new Calculadora();
        int resultado = calc.multiplicar(3, 5);
        assertEquals(15, resultado, "3 * 5 debería ser 15");
    }

    @Test
    void dividir_deberiaDividirCorrectamente() {
        Calculadora calc = new Calculadora();
        int resultado = calc.dividir(8, 2);
        assertEquals(4, resultado, );
    }
}
