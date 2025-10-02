package es.upm.ejerciciosexamen;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ej2_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>();
        int numero;

        System.out.println("Introduzca números enteros positivos. Introduzca un número negativo para terminar.");

        while (true) {
            numero = sc.nextInt();
            if (numero < 0) {
                System.out.println("Número negativo detectado. Fin de la entrada.");
                break;
            }
            numeros.add(numero);
        }

        if (numeros.isEmpty()) {
            System.out.println("No se introdujeron números positivos.");
        } else {
            int min = numeros.get(0);
            int max = numeros.get(0);

            for (int n : numeros) {
                if (n < min) min = n;
                if (n > max) max = n;
            }

            System.out.println("El número mínimo es: " + min);
            System.out.println("El número máximo es: " + max);
        }

        sc.close();
    }
}

