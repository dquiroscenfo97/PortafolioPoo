package cr.ac.ucenfotec.bl.entities;

import cr.ac.ucenfotec.bl.exceptions.ConfiguracionInvalidaException;

public class ConfiguracionJuego {
    // Atributos (inmutables: es un objeto de valor, igual que Coordenada)
    private final String nombreJugador;
    private final int filas;
    private final int columnas;
    private final int minas;

    // Constructor con validación de dominio integrada
    public ConfiguracionJuego(String nombreJugador, int filas, int columnas, int minas) throws ConfiguracionInvalidaException {
        // 1. Validar dimensiones
        if (filas <= 0 || columnas <= 0) {
            throw new ConfiguracionInvalidaException("Las dimensiones del tablero (filas y columnas) deben ser mayores a cero.");
        }

        // 2. Validar cantidad de minas
        if (minas <= 0) {
            throw new ConfiguracionInvalidaException("El número de minas debe ser mayor a cero.");
        }

        // 3. Validar que haya al menos una celda segura
        if (minas >= (filas * columnas)) {
            throw new ConfiguracionInvalidaException("El número de minas (" + minas + ") debe ser menor que el total de celdas (" + (filas * columnas) + ").");
        }

        // Si pasa todas las validaciones, se asignan los valores (el objeto es seguro)
        this.nombreJugador = nombreJugador;
        this.filas = filas;
        this.columnas = columnas;
        this.minas = minas;
    }

    // Regla de dominio: se mantiene por si se necesita consultar el estado,
    // aunque el constructor ya garantiza que un objeto instanciado es válido.
    public boolean esValida() {
        return filas > 0 && columnas > 0 && minas > 0 && minas < (filas * columnas);
    }

    // Métodos de consulta (Getters)
    public String getNombreJugador() {
        return nombreJugador;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getMinas() {
        return minas;
    }
}