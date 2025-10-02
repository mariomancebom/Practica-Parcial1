package es.upm.ejerciciosexamen;

public class Ej3_3 {

	public static void main(String[] args) {
		int[] modulos = new int[300];
		for (int i = 0; i < modulos.length; i++) {
			modulos[i] = i % 16;
		}
		System.out.println(modulos[30]);
	}
}
