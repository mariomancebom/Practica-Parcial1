package es.upm.ejerciciosexamen;

import java.util.ArrayList;
import java.util.List;

public class Ej2_3 {

	public static void main(String[] args) {
		int suma = 0;
		int contador = 0;
		List<Integer> multiplos = new ArrayList<>();
		for (int i = 1; i < 101; i++) {
			if (i % 5 == 0) {
				suma = i + suma;
				contador++;
				multiplos.add(i);
			}
		}
		System.out.println("Los multiplos de 5 son " + multiplos + " ,su suma es " + suma + " y son un total de "
				+ contador + " numeros");
	}
}
