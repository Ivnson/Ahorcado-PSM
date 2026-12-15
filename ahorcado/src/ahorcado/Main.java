package ahorcado;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// 1. CREA UN OBJETO Palabras
		// Palabras gestorPalabras = new Palabras();

		// 2. LLAMA A elegirPalabra() Y GUARDA EL RESULTADO
		// String palabraSecreta = gestorPalabras.elegirPalabra();

		// 3. MUESTRALO POR PANTALLA (SOLO PARA PROBAR)
		// System.out.println("La palabra elegida es: " + palabraSecreta);

		// Palabras gestorPalabras = new Palabras();

		// String palabraSecreta = gestorPalabras.elegirPalabra();

		// Partida partida = new Partida(palabraSecreta);

		// System.out.println(partida.mostrarPalabra());

		Scanner teclado = new Scanner(System.in);
		Palabras gestorPalabras = new Palabras();

		// PUNTOS DE CADA JUGADOR
		int puntosJugador1 = 0;
		int puntosJugador2 = 0;

		// SE JUEGAN 5 RONDAS Y LOS ROLES SE ALTERNAN EN CADA UNA
		for (int ronda = 1; ronda <= 5 && puntosJugador1 < 3 && puntosJugador2 < 3; ronda++) {
			// EN LAS RONDAS IMPARES PROPONE EL JUGADOR 1; EN LAS PARES, EL 2
			int proponente = 2;
			int adivinador = 1;
			if (ronda % 2 == 1) {
				proponente = 1;
				adivinador = 2;
			}

			System.out.println("\nRonda " + ronda + ": el Jugador " + proponente
					+ " propone la palabra y el Jugador " + adivinador + " adivina.");

			// PIDE LA PALABRA HASTA QUE SEA VÁLIDA
			String palabraSecreta = "";
			while (!gestorPalabras.esValida(palabraSecreta)) {
				System.out.print("Jugador " + proponente + ", escribe la palabra secreta: ");
				palabraSecreta = teclado.next().toUpperCase();
			}

			// "BORRA" LA PANTALLA PARA QUE EL OTRO JUGADOR NO LA VEA
			for (int i = 0; i < 50; i++) {
				System.out.println();
			}

			Partida partida = new Partida(palabraSecreta);

			// BUCLE: MIENTRAS NO SE HAYA PERDIDO NI GANADO
			while (!partida.haPerdido() && !partida.haGanado()) {
				// MUESTRA LA PALABRA
				System.out.println("\nPalabra: " + partida.mostrarPalabra());

				// PIDE UNA LETRA CON teclado.next() Y COGE charAt(0)
				System.out.print("Introduce una letra: ");
				char letra = teclado.next().charAt(0);

				// SI LA LETRA YA SE PROBÓ, AVISA Y NO CUENTA INTENTO
				if (partida.yaProbada(letra)) {
					System.out.println("Ya habías probado esa letra.");
					continue;
				}

				// LLAMA A partida.probarLetra(...)
				boolean acierto = partida.probarLetra(letra);

				// SI HA FALLADO, MUESTRA partida.mostrarFallos()
				if (!acierto) {
					System.out.println("Fallaste: " + partida.mostrarFallos());
				}
			}

			// AL SALIR, INFORMA DEL RESULTADO
			if (partida.haGanado()) {
				System.out.println("\n¡Felicidades! Has ganado la partida: " + partida.mostrarPalabra());
			} else {
				System.out.println("\nGame over. Has perdido la partida.");
			}

			// SI SE ADIVINA, PUNTO PARA EL ADIVINADOR; SI NO, PARA EL PROPONENTE
			int ganadorRonda = proponente;
			if (partida.haGanado()) {
				ganadorRonda = adivinador;
			}
			if (ganadorRonda == 1) {
				puntosJugador1++;
			} else {
				puntosJugador2++;
			}
			System.out.println("Punto para el Jugador " + ganadorRonda + ".");
			System.out.println("Marcador: Jugador 1 = " + puntosJugador1 + " | Jugador 2 = " + puntosJugador2);
		}

		// ANUNCIA AL GANADOR DE LA PARTIDA
		int ganador = 2;
		if (puntosJugador1 > puntosJugador2) {
			ganador = 1;
		}
		System.out.println("\nGanador de la partida: Jugador " + ganador);

		teclado.close();
	}
}