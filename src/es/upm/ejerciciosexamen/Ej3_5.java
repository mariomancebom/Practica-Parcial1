package es.upm.ejerciciosexamen;

import java.util.Random;

public class Ej3_5 {
	public static void main(String[] args) {
		Random rand = new Random();
		float suma = 0;
		float[] numeros = new float[5];
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = rand.nextFloat(11);
		}
		for (int i = 0; i < numeros.length; i++) {
			suma = numeros[i] + suma;
		}
		float promedio = suma / 5;
		System.out.println("El promedio es " + promedio);
	}
}
