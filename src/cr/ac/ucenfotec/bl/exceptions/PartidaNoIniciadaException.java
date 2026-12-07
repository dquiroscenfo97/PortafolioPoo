package cr.ac.ucenfotec.bl.exceptions;

public class PartidaNoIniciadaException extends Exception {
    public PartidaNoIniciadaException() {
        super("No se puede realizar esta acción porque la partida no ha sido iniciada.");
    }

    public PartidaNoIniciadaException(String message) {
        super(message);
    }

    public PartidaNoIniciadaException(String message, Throwable cause) {
        super(message, cause);
    }
}