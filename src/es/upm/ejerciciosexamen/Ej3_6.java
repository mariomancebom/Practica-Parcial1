package es.upm.ejerciciosexamen;

import java.util.Random;

public class Ej3_6 {
	public static void main(String[] args) {
		Random rand = new Random();
		float[][] matriz = new float[5][5];
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz.length; j++) {
				matriz[i][j] = rand.nextFloat();
			}
		}

		float[] maximosPorFila = new float[matriz.length];

		for (int i = 0; i < matriz.length; i++) {
			float max = matriz[i][0];
			for (int j = 1; j < matriz[i].length; j++) {
				if (matriz[i][j] > max) {
					max = matriz[i][j];
				}
			}
			maximosPorFila[i] = max;
		}
		for (int i = 0; i < maximosPorFila.length; i++) {
			System.out.println("Máximo de la fila " + i + ": " + maximosPorFila[i]);
		}
	}
}