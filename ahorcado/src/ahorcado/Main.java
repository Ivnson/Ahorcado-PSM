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
        
        // Preparamos la palabra y la partida
        Palabras gestorPalabras = new Palabras();
        String palabraSecreta = gestorPalabras.elegirPalabra();
        Partida partida = new Partida(palabraSecreta);
        
        // BUCLE: POR AHORA, REPITE UN NUMERO FIJO DE VECES PARA PROBAR (ej. 10 intentos)
        for (int i = 0; i < 10; i++) {
            // 1. MUESTRA LA PALABRA
            System.out.println("\nPalabra: " + partida.mostrarPalabra());
            
            // 2. PIDE UNA LETRA Y LEELA CON teclado.nextLine()
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine();
            
            // Comprobamos que no haya pulsado Enter vacío para evitar errores
            if (entrada.length() > 0) {
                char letra = entrada.charAt(0);
                
                // 3. LLAMA A partida.probarLetra(...) CON LA PRIMERA LETRA
                boolean acierto = partida.probarLetra(letra);
                
                if (acierto) {
                    System.out.println("¡Bien! La letra está en la palabra.");
                } else {
                    System.out.println("Fallaste, esa letra no está.");
                }
            }
        }
        
        System.out.println("\nFin de la prueba. La palabra era: " + palabraSecreta);
        teclado.close();
		
	}
}