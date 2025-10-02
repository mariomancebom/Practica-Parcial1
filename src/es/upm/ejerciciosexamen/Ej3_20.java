package es.upm.ejerciciosexamen;

public class Ej3_20 {

	public static int[] interpolacion(int[] muestras) {
		int[] arr = new int[muestras.length * 2 - 1];
		for (int i = 0; i < muestras.length - 1; i++) {
			arr[2 * i] = muestras[i];
			arr[2 * i + 1] = (muestras[i] + muestras[i + 1]) / 2;
		}
		arr[arr.length - 1] = muestras[muestras.length - 1];
		return arr;
	}
}
