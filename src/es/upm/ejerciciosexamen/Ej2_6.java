package es.upm.ejerciciosexamen;

import java.util.List;
import java.util.ArrayList;

public class Ej2_6 {

	public static void main(String[] args) {
		List<Integer> nPrimos = new ArrayList<>();
		for (int i = 2; i < 101; i++) {
			boolean esPrimo = true;
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					esPrimo = false;
					break;
				}
			}
			if (esPrimo) {

				nPrimos.add(i);
			}
		}
		System.out.println(nPrimos);
	}
}
