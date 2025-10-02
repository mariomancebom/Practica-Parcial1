package es.upm.ejerciciosexamen;

public class Ej2_5 {

	public static void main(String[] args) {
		for (int i = 1; i < 11; i++) {
			System.out.println("La tabla de multiplicar del " + i);
			for (int j = 1; j < 11; j++) {
				System.out.println(i + "x" + j + "=" + (i * j));
			}
		}
	}

}
