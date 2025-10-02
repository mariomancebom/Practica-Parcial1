package es.upm.ejerciciosexamen;

public class Ej3_9 {

	public static void main(String[] args) {
		char[] letras= {'a', 'b', 'c', 'd', 'e'};
		int derecha = 4;
		int izquierda=0;
		char inv=0;
		for(int i=0; i<letras.length;i++) {
			if (derecha>izquierda) {
				inv=letras[derecha];
				letras[derecha]=letras[izquierda];
				letras[izquierda]=inv;
				derecha--;
				izquierda++;
			}
		}
		System.out.println(letras);
	}

}
