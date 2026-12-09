package ahorcado;

public class Partida {

    // PALABRA QUE HAY QUE ADIVINAR
    private String palabraSecreta;

    // CONSTRUCTOR: RECIBE LA PALABRA SECRETA
    public Partida(String palabraSecreta) {
        // GUARDA LA PALABRA EN EL ATRIBUTO
        this.palabraSecreta = palabraSecreta;
    }

    // DEVUELVE LA PALABRA COMO GUIONES, UNO POR LETRA
    public String mostrarPalabra() {
        // 1. CREA UN String VACIO PARA IR CONSTRUYENDO EL RESULTADO
        String resultado = "";
        
        // 2. RECORRE LA PALABRA CON UN for POR INDICE (length())
        for (int i = 0; i < palabraSecreta.length(); i++) {
            // 3. POR CADA LETRA, AÑADE UN GUION Y UN ESPACIO
            resultado += "_ ";
        }
        
        // 4. DEVUELVE EL RESULTADO
        return resultado;
    }
}