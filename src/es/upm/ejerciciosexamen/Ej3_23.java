package es.upm.ejerciciosexamen;

import java.util.Scanner;

public class Ej3_23 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digame el numero de filas de la primera matriz ");
		int filasA = sc.nextInt();
		System.out.println("Digame el numero de columnas de la primera matriz ");
		int columnasA = sc.nextInt();

		System.out.println("Digame el numero de filas de la segunda matriz ");
		int filasB = sc.nextInt();
		System.out.println("Digame el numero de columnas de la segunda matriz ");
		int columnasB = sc.nextInt();
		
		int[][] matrizA=new int[filasA][columnasA];
		int[][] matrizB=new int [filasB][columnasB];
		
		if(columnasA!= filasB) {
			sc.close();
			return;
		}
		System.out.println("Ingrese los datos de la matriz A");
		for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasA; j++) {
            	matrizA[i][j]=sc.nextInt();          
            	}
            }
		System.out.println("Ingrese los datos de la matriz B");
		for (int i = 0; i < filasB; i++) {
            for (int j = 0; j < columnasB; j++) {
            	matrizB[i][j]=sc.nextInt();          
            	}
            }
		int[][] resultado= new int[filasA][columnasB];
		for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasB; j++) {
                int suma = 0;
                for (int k = 0; k < columnasA; k++) {
                    suma += matrizA[i][k] * matrizB[k][j];
                }
                resultado[i][j] = suma;
            }
        }
	}
}
