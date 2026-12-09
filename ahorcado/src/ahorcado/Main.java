package ahorcado;

public class Main {

	public static void main(String[] args) {
		// 1. CREA UN OBJETO Palabras
		// Palabras gestorPalabras = new Palabras();

		// 2. LLAMA A elegirPalabra() Y GUARDA EL RESULTADO
		// String palabraSecreta = gestorPalabras.elegirPalabra();

		// 3. MUESTRALO POR PANTALLA (SOLO PARA PROBAR)
		// System.out.println("La palabra elegida es: " + palabraSecreta);

		Palabras gestorPalabras = new Palabras();
		
		String palabraSecreta = gestorPalabras.elegirPalabra();
		
		Partida partida = new Partida(palabraSecreta);
		
		System.out.println(partida.mostrarPalabra());
	}
}