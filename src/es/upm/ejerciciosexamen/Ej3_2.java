package es.upm.ejerciciosexamen;

import java.util.Random;

public class Ej3_2 {

	public static void main(String[] args) {
		int[] arr = new int[10];
		int valor = 7;
		Random rand = new Random();
		for (int i = 0; i < arr.length; i++) {
			arr[i] = rand.nextInt(11);
		}
		for (int j = 0; j < arr.length; j++) {
			if (valor == arr[j]) {
				System.out.println("Posicion del valor " + j);
				break;
			} else {
				System.out.println("El numero no se ha encontrado en el array");
			}
		}
	}

}
