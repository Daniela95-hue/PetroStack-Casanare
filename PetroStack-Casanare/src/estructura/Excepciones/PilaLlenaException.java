package estructura.Excepciones;

public class PilaLlenaException extends Exception {
    public PilaLlenaException() {
        super("La pila está llena.");
    }
}