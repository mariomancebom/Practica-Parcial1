package es.upm.ejerciciosexamen;

public class Ej2_1 {
	public static void main(String[] args) {
		short dias = 365;
		short horas = 24;
		short minutos = 60;
		short segundos = 60;

		int segundosAño = segundos * minutos * horas + dias;
		System.out.println("Un año tiene " + segundosAño + " segundos");

	}
}
