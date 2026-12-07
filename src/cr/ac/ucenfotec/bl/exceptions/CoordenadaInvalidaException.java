package cr.ac.ucenfotec.bl.exceptions;

public class CoordenadaInvalidaException extends Exception {
    public CoordenadaInvalidaException() {
        super("La coordenada ingresada está fuera de los límites del tablero.");
    }

    public CoordenadaInvalidaException(String message) {
        super(message);
    }

    public CoordenadaInvalidaException(String message, Throwable cause) {
        super(message, cause);
    }
}