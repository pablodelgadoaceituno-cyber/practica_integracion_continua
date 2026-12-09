/**
 *  NO SÉ PARA QUÉ ES ESTO
 * Autor: Pablo Delgado Aceituno
 * Fecha: 03/12/2026
 * 
 * 
 */
package com.iescastelar.tests;

import  org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.iescastelar.Calculadora;

class CalculadoraTest{
    final Calculadora calculadora = new Calculadora();

    @Test
    void sumarDosNumerosPositivos(){
        assertEquals(5, calculadora.sumar(2, 3));
    }
}