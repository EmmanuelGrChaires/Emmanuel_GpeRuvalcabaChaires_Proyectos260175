/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

/**
 *
 * @author LENOVO
 */



public class CalculoErrores {

    public static double calcularErrorAbsoluto(double valorReal, double valorAprox) {
        return Math.abs(valorReal - valorAprox);
    }

    public static double calcularErrorRelativo(double valorReal, double valorAprox) {
        if (valorReal == 0) return 0;
        return (calcularErrorAbsoluto(valorReal, valorAprox) / Math.abs(valorReal)) * 100;
    }
}
