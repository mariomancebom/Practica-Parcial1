package es.upm.ejerciciosexamen;

import java.util.Scanner;

public class Ej3_11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int contador = 0;
		int suma = 0;
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		int numero = 1;
		System.out.println("Escriba todos los numeros enteros que quiera hasta que escriba el 0");
		while (numero != 0) {
			numero = sc.nextInt();
			if (numero == 0) {
				break;
			}
			suma = numero + suma;
			contador++;
			if (numero < min)
				min = numero;
			if (numero > max)
				max = numero;
		}
		double media = suma / contador;
		System.out.println("La media es " + media + "\nEl maximo es " + max + "\nEl minimo es " + min);
	}
}
