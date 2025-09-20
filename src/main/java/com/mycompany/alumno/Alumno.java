/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.alumno;

import java.util.Scanner;

/**
 *
 * @author alhez_000
 */
public class Alumno {

    String nombre;
    int[] calificaciones = new int[5];

    // Método para calcular el promedio
    double calcularPromedio(int[] calificaciones) {
        int suma = 0;
        for (int i = 0; i < calificaciones.length; i++) {
            suma += calificaciones[i];
        }
        return (double) suma / calificaciones.length;
    }

    
    char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    
    void imprimirResultados(double promedio, char calificacion) {
        System.out.println("Promedio final de: " + nombre +"es"+ promedio);
        System.out.println("Calificacion: " + calificacion);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno alumno = new Alumno();

        // Pedimos el nombre (aunque no se imprimirá al final)
        System.out.print("Escribe nombre del estudiante: ");
        alumno.nombre = sc.nextLine();

        System.out.println("Escribe las calificaciones");
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Calificacion:" + (i + 1) + ": ");
            alumno.calificaciones[i] = sc.nextInt();
        }

        
        double promedio = alumno.calcularPromedio(alumno.calificaciones);
        char calificacion = alumno.obtenerCalificacionFinal(promedio);

        
        alumno.imprimirResultados(promedio, calificacion);

        sc.close();
    }
}
