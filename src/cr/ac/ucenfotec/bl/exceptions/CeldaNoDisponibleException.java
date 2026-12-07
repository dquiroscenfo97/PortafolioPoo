package cr.ac.ucenfotec.bl.exceptions;

public class CeldaNoDisponibleException extends Exception {
    public CeldaNoDisponibleException() {
        super("La celda seleccionada ya está revelada o tiene una bandera colocada.");
    }

    public CeldaNoDisponibleException(String message) {
        super(message);
    }

    public CeldaNoDisponibleException(String message, Throwable cause) {
        super(message, cause);
    }
}