/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana12;

import java.util.Scanner;


/**
 *
 * @author HP
 */
public class SEMANA12 {
    public static void main(String[] args) {
        
 try (Scanner teclado = new Scanner(System.in)){
        int[][] asientos = new int[3][4];  
        System.out.println("--- SISTEMA DE RESERVAS DE CINE ---");
        System.out.println("\nEstado actual de la sala (0=Libre, 1=Reservado):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nSeleccione su asiento:");
        System.out.print("Ingrese fila (0-2): ");
        int fila = teclado.nextInt();
        System.out.print("Ingrese columna (0-3): ");
        int col = teclado.nextInt();
        if (fila >= 0 && fila < 3 && col >= 0 && col < 4) {
            asientos[fila][col] = 1;
            System.out.println("\n¡Asiento reservado con exito!");
        } else {
            System.out.println("\nError: Posicion fuera de rango.");
        }
        System.out.println("\nMAPA ACTUALIZADO DE LA SALA:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + "\t");
            }
            System.out.println(); // Salto de linea por fila
        }
        teclado.close();
    }
}}