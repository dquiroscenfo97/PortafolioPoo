package cr.ac.ucenfotec.bl.exceptions;

public class ConfiguracionInvalidaException extends Exception {
    public ConfiguracionInvalidaException() {
        super("La configuración del juego es inválida. Las dimensiones deben ser positivas y las minas deben estar entre 1 y el total de celdas menos 1.");
    }

    public ConfiguracionInvalidaException(String message) {
        super(message);
    }

    public ConfiguracionInvalidaException(String message, Throwable cause) {
        super(message, cause);
    }
}