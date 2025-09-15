/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LENOVO
 */

import Implementaciones.CalculoErrores;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculoErroresTest {

    @Test
    public void testErrorAbsoluto() {
        double valorReal = 10.0;
        double valorAprox = 8.5;

        double esperado = 1.5;
        double resultado = CalculoErrores.calcularErrorAbsoluto(valorReal, valorAprox);

        assertEquals(esperado, resultado, 1e-6, "El error absoluto debe ser correcto");
    }

    @Test
    public void testErrorRelativo() {
        double valorReal = 10.0;
        double valorAprox = 8.5;

        double esperado = 15.0; // 1.5 / 10 * 100
        double resultado = CalculoErrores.calcularErrorRelativo(valorReal, valorAprox);

        assertEquals(esperado, resultado, 1e-6, "El error relativo debe ser correcto");
    }

    @Test
    public void testErrorRelativoConValorRealCero() {
        double valorReal = 0.0;
        double valorAprox = 5.0;

        double resultado = CalculoErrores.calcularErrorRelativo(valorReal, valorAprox);

        assertEquals(0.0, resultado, 1e-6, "Si el valor real es 0, el error relativo debe ser 0");
    }
}
