package ahorcado;

import java.util.Random;

public class Palabras {

	// CONJUNTO PREDEFINIDO DE PALABRAS
	private String[] listaPalabras = {
		"JAVA", "PROGRAMACION", "COMPUTADORA", "TECLADO",
		"PANTALLA", "VARIABLE", "OBJETO", "ALGORITMO"
	};

	// DEVUELVE UNA PALABRA AL AZAR DE LA LISTA
	public String elegirPalabra() {
		Random random = new Random();
		int indice = random.nextInt(listaPalabras.length);
		return listaPalabras[indice];
	}

	// DEVUELVE true SI LA PALABRA NO ESTÁ VACÍA Y SOLO TIENE LETRAS
	public boolean esValida(String palabra) {
		if (palabra.length() == 0) {
			return false;
		}
		for (int i = 0; i < palabra.length(); i++) {
			if (!Character.isLetter(palabra.charAt(i))) {
				return false;
			}
		}
		return true;
	}
}