/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alejandra.arreglos;

/**
 *
 * @author alejandra
 */
public class BusquedaRutas {
    public static void main(String[] args) {
        int[][] matriz = {
            {0, 1, 2},
            {3, 9, 5}
        };

        boolean encontrado = false;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 9) {
                    encontrado = true;
                }
            }
        }

        System.out.println("¿Se encontró el número 9?: " + encontrado);
    }
}