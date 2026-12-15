package ahorcado;

public class Partida {

	// PALABRA QUE HAY QUE ADIVINAR
	private String palabraSecreta;
	private boolean[] letrasAcertadas;

	// CONTADOR DE FALLOS (EMPIEZA EN 0)
	private int intentosFallidos;

	// TEXTO DE CADA ESTADO, DE 0 A 6 FALLOS
	private String[] estadosFallos = { "", "ga", "game", "game o", "game ov", "game ove", "game over" };

	// LETRAS QUE YA SE HAN PROBADO (EN MAYÚSCULA)
	private String letrasProbadas = "";

	// CONSTRUCTOR: RECIBE LA PALABRA SECRETA
	public Partida(String palabraSecreta) {
		this.palabraSecreta = palabraSecreta;
		this.letrasAcertadas = new boolean[palabraSecreta.length()];
		this.intentosFallidos = 0;
	}

	// DEVUELVE true SI LA LETRA YA SE HABÍA PROBADO
	public boolean yaProbada(char letra) {
		return letrasProbadas.indexOf(Character.toUpperCase(letra)) >= 0;
	}

	// COMPRUEBA SI LA LETRA ESTÁ EN LA PALABRA
	public boolean probarLetra(char letra) {
		boolean acierto = false;

		// Convertimos a mayúscula por si el usuario escribe en minúscula
		letra = Character.toUpperCase(letra);

		// GUARDA LA LETRA COMO PROBADA
		letrasProbadas += letra;

		for (int i = 0; i < palabraSecreta.length(); i++) {
			// SI LA LETRA EN i COINCIDE CON letra:
			if (palabraSecreta.charAt(i) == letra) {
				letrasAcertadas[i] = true; // MARCA letrasAcertadas[i] COMO true
				acierto = true; // Y PON acierto A true
			}
		}

		if (acierto == false) {
			intentosFallidos++;
		}

		return acierto;
	}

	// DEVUELVE EL TEXTO QUE CORRESPONDE AL NUMERO DE FALLOS
	public String mostrarFallos() {
		return estadosFallos[intentosFallidos];
	}

	// DEVUELVE true SI intentosFallidos HA LLEGADO A 6
	public boolean haPerdido() {
		return intentosFallidos >= 6;
	}

	// DEVUELVE LA PALABRA CON LAS LETRAS ADIVINADAS Y GUIONES EN EL RESTO
	public String mostrarPalabra() {
		String resultado = "";

		for (int i = 0; i < palabraSecreta.length(); i++) {
			// SI letrasAcertadas[i] ES true, AÑADE LA LETRA Y UN ESPACIO
			if (letrasAcertadas[i]) {
				resultado += palabraSecreta.charAt(i) + " ";
			} else {
				// SI NO, AÑADE "_ "
				resultado += "_ ";
			}
		}
		return resultado;
	}

	// DEVUELVE true SI TODAS LAS LETRAS ESTAN ACERTADAS
	public boolean haGanado() {
		// RECORRE letrasAcertadas CON UN for POR INDICE
		for (int i = 0; i < letrasAcertadas.length; i++) {
			// SI ENCUENTRAS UNA POSICION A false, DEVUELVE false
			if (!letrasAcertadas[i]) {
				return false;
			}
		}
		// SI TERMINA EL BUCLE SIN ENCONTRARLA, DEVUELVE true
		return true;
	}
}