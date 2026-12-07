package cr.ac.ucenfotec.bl.entities;

import cr.ac.ucenfotec.bl.exceptions.CeldaNoDisponibleException;
import cr.ac.ucenfotec.bl.exceptions.CoordenadaInvalidaException;

public class Tablero {
    // Atributos
    private Celda[][] matrizCeldas;
    private int filas;
    private int columnas;
    private int totalMinas;

    public Tablero(int filas, int columnas, int totalMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.totalMinas = totalMinas;
        this.matrizCeldas = new Celda[filas][columnas];
    }

    public void inicializarTablero(GeneradorPosiciones generador) {
        boolean[][] hayMina = new boolean[filas][columnas];
        int minasColocadas = 0;

        while (minasColocadas < totalMinas) {
            Coordenada coordenadaGenerada = generador.generarCoordenada(filas, columnas);
            while (hayMina[coordenadaGenerada.getFila()][coordenadaGenerada.getColumna()]) {
                coordenadaGenerada = generador.generarCoordenada(filas, columnas);
            }
            hayMina[coordenadaGenerada.getFila()][coordenadaGenerada.getColumna()] = true;
            minasColocadas++;
        }

        for (int i = 0; i < matrizCeldas.length; i++) {
            for (int j = 0; j < matrizCeldas[i].length; j++) {
                if (hayMina[i][j]) {
                    matrizCeldas[i][j] = new CeldaMina(i, j);
                } else {
                    int minasAlrededor = 0;
                    for (int desplazamientoFila = -1; desplazamientoFila <= 1; desplazamientoFila++) {
                        for (int desplazamientoColumna = -1; desplazamientoColumna <= 1; desplazamientoColumna++) {
                            if (desplazamientoFila != 0 || desplazamientoColumna != 0) {
                                int filaVecina = i + desplazamientoFila;
                                int columnaVecina = j + desplazamientoColumna;
                                if (filaVecina >= 0 && filaVecina < hayMina.length &&
                                        columnaVecina >= 0 && columnaVecina < hayMina[0].length) {
                                    if (hayMina[filaVecina][columnaVecina]) {
                                        minasAlrededor++;
                                    }
                                }
                            }
                        }
                    }
                    matrizCeldas[i][j] = new CeldaNumero(i, j, minasAlrededor);
                }
            }
        }
    }

   // Métodos refactorizados con exceptions

    public boolean revelarCelda(int fila, int columna) throws CoordenadaInvalidaException, CeldaNoDisponibleException {
        // 1. Validar límites (Lanza excepción si falla)
        validarCoordenadas(fila, columna);

        Celda celda = matrizCeldas[fila][columna];
        if (celda == null) {
            throw new CeldaNoDisponibleException("La celda en [" + fila + ", " + columna + "] no está inicializada.");
        }

        // 2. Validar estado de la celda (Lanza excepción si falla)
        if (celda.estaRevelada() || celda.tieneBandera()) {
            throw new CeldaNoDisponibleException("La celda en [" + fila + ", " + columna + "] ya está revelada o tiene bandera.");
        }

        // 3. Si llegamos aquí, la acción es válida. Revelamos la celda.
        celda.revelar();

        // 4. Lógica de resultado del juego
        if (celda.esMina()) {
            return true; // El jugador perdió
        }

        // 5. Si no es mina y es un 0, revelamos vecinas en cascada
        if (celda.requiereRevelarVecinas()) {
            revelarVecinas(fila, columna);
        }

        // 6. Si no es mina, retornamos false (el juego continúa)
        return false;
    }

    public void marcarBandera(int fila, int columna) throws CoordenadaInvalidaException, CeldaNoDisponibleException {
        validarCoordenadas(fila, columna);

        Celda celda = matrizCeldas[fila][columna];
        if (celda == null) {
            throw new CeldaNoDisponibleException("La celda en la posición [" + fila + ", " + columna + "] no está inicializada.");
        }
        if (celda.estaRevelada()) {
            throw new CeldaNoDisponibleException("No se puede colocar una bandera en una celda ya revelada.");
        }

        celda.alternarBandera();
    }

    // ========================================================================
    // MÉTODOS AUXILIARES Y GETTERS
    // ========================================================================

    private void validarCoordenadas(int fila, int columna) throws CoordenadaInvalidaException {
        if (fila < 0 || fila >= this.filas || columna < 0 || columna >= this.columnas) {
            throw new CoordenadaInvalidaException("Las coordenadas [" + fila + ", " + columna + "] están fuera de los límites del tablero (" + this.filas + "x" + this.columnas + ").");
        }
    }

    private void revelarVecinas(int fila, int columna) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) continue;

                int vecinaFila = fila + df;
                int vecinaColumna = columna + dc;

                // Validamos límites internamente para evitar overhead de excepciones en la recursión
                if (vecinaFila >= 0 && vecinaFila < filas && vecinaColumna >= 0 && vecinaColumna < columnas) {
                    Celda vecina = matrizCeldas[vecinaFila][vecinaColumna];

                    // Solo procesamos si es válida y no ha sido tocada
                    if (vecina != null && !vecina.estaRevelada() && !vecina.tieneBandera()) {
                        vecina.revelar();
                        if (vecina.requiereRevelarVecinas() && !vecina.esMina()) {
                            revelarVecinas(vecinaFila, vecinaColumna);
                        }
                    }
                }
            }
        }
    }

    public boolean quedanCeldasSegurasOcultas() {
        for (int i = 0; i < matrizCeldas.length; i++) {
            for (int j = 0; j < matrizCeldas[i].length; j++) {
                Celda celda = matrizCeldas[i][j];
                if (celda != null && !celda.estaRevelada() && !celda.esMina()) {
                    return true;
                }
            }
        }
        return false;
    }

    public EstadoCelda obtenerEstado(int fila, int columna) throws CoordenadaInvalidaException {
        validarCoordenadas(fila, columna);
        Celda celda = matrizCeldas[fila][columna];

        if (celda == null) return EstadoCelda.OCULTA;
        if (celda.estaRevelada()) return EstadoCelda.REVELADA;
        if (celda.tieneBandera()) return EstadoCelda.BANDERA;

        return EstadoCelda.OCULTA;
    }

    public String obtenerValor(int fila, int columna) throws CoordenadaInvalidaException {
        validarCoordenadas(fila, columna);
        Celda celda = matrizCeldas[fila][columna];

        if (celda == null || !celda.estaRevelada()) {
            return "";
        }
        return celda.valorRevelado();
    }

    public String dibujar() {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matrizCeldas[i][j] == null) {
                    texto.append("? ");
                    continue;
                }

                EstadoCelda estado;
                String valor = "";

                try {
                    estado = obtenerEstado(i, j);
                    if (estado == EstadoCelda.REVELADA) {
                        valor = obtenerValor(i, j);
                    }
                } catch (CoordenadaInvalidaException e) {

                    estado = EstadoCelda.OCULTA;
                }

                switch (estado) {
                    case REVELADA:
                        texto.append(valor).append(" ");
                        break;
                    case BANDERA:
                        texto.append("F ");
                        break;
                    default:
                        texto.append("- ");
                        break;
                }
            }
            texto.append("\n");
        }
        return texto.toString();
    }
}