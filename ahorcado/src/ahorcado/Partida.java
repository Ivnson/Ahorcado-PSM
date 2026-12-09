package ahorcado;

public class Partida {

    // PALABRA QUE HAY QUE ADIVINAR
    private String palabraSecreta;
    private boolean[] letrasAcertadas;

    // CONSTRUCTOR: RECIBE LA PALABRA SECRETA
    public Partida(String palabraSecreta) {
        this.palabraSecreta = palabraSecreta;
        this.letrasAcertadas = new boolean[palabraSecreta.length()];
    }

    // COMPRUEBA SI LA LETRA ESTÁ EN LA PALABRA
    public boolean probarLetra(char letra) {
        boolean acierto = false;
        
        // Convertimos a mayúscula por si el usuario escribe en minúscula
        letra = Character.toUpperCase(letra);
        
        for (int i = 0; i < palabraSecreta.length(); i++) {
            // SI LA LETRA EN i COINCIDE CON letra:
            if (palabraSecreta.charAt(i) == letra) {
                letrasAcertadas[i] = true; // MARCA letrasAcertadas[i] COMO true
                acierto = true;            // Y PON acierto A true
            }
        }
        return acierto;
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
}