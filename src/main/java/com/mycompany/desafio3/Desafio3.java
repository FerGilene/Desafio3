/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.desafio3;

/**
 *
 * @author Equipo
 */
import java.util.Random;

public class Desafio3 {
    public static void main(String[] args) {
        Random random = new Random();
        int sumaImpares = 0;

        while (sumaImpares <= 25) {
            int numero = random.nextInt(11);  // Genera entero entre 0 y 10
            if (numero % 2 == 0) {
                System.out.println(numero + " es par.");
            } else {
                System.out.println(numero + " no es par.");
                sumaImpares += numero;
            }
        }

        System.out.println("La suma de los valores impares es: " + sumaImpares);
    }
}