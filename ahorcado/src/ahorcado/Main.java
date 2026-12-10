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

		//Palabras gestorPalabras = new Palabras();
		
		//String palabraSecreta = gestorPalabras.elegirPalabra();
		
		//Partida partida = new Partida(palabraSecreta);
		
		//System.out.println(partida.mostrarPalabra());
		
		Scanner teclado = new Scanner(System.in);
        Palabras gestorPalabras = new Palabras();
        Partida partida = new Partida(gestorPalabras.elegirPalabra());

        // BUCLE: MIENTRAS NO SE HAYA PERDIDO NI GANADO
        while (!partida.haPerdido() && !partida.haGanado()) {
            // MUESTRA LA PALABRA
            System.out.println("\nPalabra: " + partida.mostrarPalabra());

            // PIDE UNA LETRA CON teclado.next() Y COGE charAt(0)
            System.out.print("Introduce una letra: ");
            char letra = teclado.next().charAt(0);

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

        teclado.close();
		
	}
}