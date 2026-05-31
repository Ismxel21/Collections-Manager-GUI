package Servicio;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.List;
import java.util.Random;

/**
 * Esta clase se encarga de variables predefinidas para las listas, también
 * contiene metodos que se incluyenen futuras operaciones.
 *
 */
public final class Log {

    private static final Random r = new Random();
    public static final List<String> NOMBRES_GATOS = List.of("Luna", "Simba", "Milo", "Bella", "Leo", "Chloe", "Oliver",
            "Lucy", "Max", "Lily");
    public static final int[] tamanios = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000, 20000, 30000,
        40000, 50000, 60000, 70000, 80000, 90000, 100000}; //
    public static final Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();

    /**
     * Método que se utiiliza para medir el tiempo de los metodos de los
     * diferentes tipos de estructuras de datos.
     *
     * @param operacion Interfaz Runnable.
     * @param nombreOperacion
     * @return retorna el tiempo en milisegundos que se demoró.
     */
    public static long medirTiempo(Runnable operacion, String nombreOperacion) {
        long inicio = System.nanoTime();
        operacion.run();
        long fin = System.nanoTime();
        long tiempo = (long) ((fin - inicio) / 1e6);
        return tiempo;
    }
/**
 * Metodo que genera la edad aleatoriamente
 * @return 
 */
    public static int generarEdad() {
        return r.nextInt(15) + 1;
    }
/**
 * Metodo que genera nombres aleatoriamente desde 
 * {@code List<String> NOMBRES_GATOS } agregandole el indice de su posición.
 * @return 
 */
    public static String generarNombre() {
        return Servicio.Log.NOMBRES_GATOS.get(r.nextInt(Servicio.Log.NOMBRES_GATOS.size()));
    }

}
