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
        // 1. CREA UN OBJETO Random
        Random random = new Random();
        
        // 2. SACA UN NUMERO ENTRE 0 Y listaPalabras.length (nextInt)
        int indice = random.nextInt(listaPalabras.length);
        
        // 3. DEVUELVE LA PALABRA EN ESA POSICION
        return listaPalabras[indice];
    }
}