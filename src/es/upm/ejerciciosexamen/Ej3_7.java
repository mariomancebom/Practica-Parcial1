package es.upm.ejerciciosexamen;

import java.util.Random;

public class Ej3_7 {

	public static void main(String[] args) {
		int[] arr = new int[5];
		Random rand = new Random();
		int mult = 9;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = rand.nextInt(11);
		}
		int[] copia = new int[5];
		for (int j = 0; j < arr.length; j++) {
			copia[j] = arr[j] * mult;
		}
		System.out.println("El numero del array normal es " + arr[0] + "\nY el numero multiplicado es " + copia[0]);
	}

}
