package main;

import Model.Gato;
import Servicio.Log;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.chart.title.LegendTitle;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

/**
 * Esta clase es una interfaz grafica de la estructura de datos List donde
 * recibe hasta 100000 datos para comparar resulatos entre ArrayList vs
 * LinkedList
 *
 */
public final class GUI_LIst extends JFrame {

    private static final Random random = new Random();
    private final HashMap<Integer, ArrayList<Gato>> listaArray = new HashMap<>();
    private final HashMap<Integer, LinkedList<Gato>> listaLinked = new HashMap<>();
    private final ArrayList<ChartFrame> graficas = new ArrayList<>();
    long inicio;
    long fin;

    /**
     * Constructor de {@link GUI_LIst}, se inicializan componentes y los botones para
     * seleccionar que tipo de comparacion/metodo usar
     */
    public GUI_LIst() {
        inicializarComponentes();
        Servicio.Personalizacion.setColorsBtn(this, Exit, btnInicio, btnaddFin, btnAccessRandom, btnaddRAndom, btnBusquedaRandom,
                btRemovefirst, btRemoveLAst, btnRemoveRandom);
        crearListasBase();
    }

    /**
     * Método donde a traves de un switch se crea y muestra el gráfico de lineas
     * dependiendo del tipo de metodo seleccionado para comparar, recibiendo
     * diferentes tamaños hasta 100000
     *
     * @param cual
     */
    public void crearYMostrarGrafico(int cual) {
        String encabezado = "";

        XYSeriesCollection dataset = new XYSeriesCollection();

        XYSeries seriesArrayList = new XYSeries("ArrayList");
        XYSeries seriesLinkedList = new XYSeries("LinkedList");

        switch (cual) {
            case 1:
                encabezado = "Tiempo de inserción al inicio vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n, Servicio.Log.medirTiempo(() -> insertarInicio(new ArrayList<>(), n), "ArrayList"));
                    seriesLinkedList.add(n, Servicio.Log.medirTiempo(() -> insertarInicio(new LinkedList<>(), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            case 2: {
                encabezado = "Tiempo de inserción al Final vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n, Servicio.Log.medirTiempo(() -> insertFIN(new ArrayList<>(), n), "ArrayList"));
                    seriesLinkedList.add(n, Servicio.Log.medirTiempo(() -> insertFIN(new LinkedList<>(), n), "LinkedList"));
                }

                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 3: {
                encabezado = "Tiempo de eliminar al inicio vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n,
                            Servicio.Log.medirTiempo(() -> removeFirst(clonarListBase(listaArray.get(n), 1), n), "ArrayList"));
                    seriesLinkedList.add(n,
                            Servicio.Log.medirTiempo(() -> removeFirst(clonarListBase(listaLinked.get(n), 2), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 4: {
                encabezado = "Tiempo de eliminar al final vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n,
                            Servicio.Log.medirTiempo(() -> removeLast(clonarListBase(listaArray.get(n), 1), n), "ArrayList"));
                    seriesLinkedList.add(n,
                            Servicio.Log.medirTiempo(() -> removeLast(clonarListBase(listaLinked.get(n), 2), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 5: {
                encabezado = "Tiempo de eliminar aleatorio vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n,
                            Servicio.Log.medirTiempo(() -> removeRandom(clonarListBase(listaArray.get(n), 1), n), "ArrayList"));
                    seriesLinkedList.add(n,
                            Servicio.Log.medirTiempo(() -> removeRandom(clonarListBase(listaLinked.get(n), 2), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 6: {
                encabezado = "Tiempo de inserción aleatorio vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n, Servicio.Log.medirTiempo(() -> insertRAndom(new ArrayList<>(), n), "ArrayList"));
                    seriesLinkedList.add(n, Servicio.Log.medirTiempo(() -> insertRAndom(new LinkedList<>(), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 7: {
                encabezado = "Tiempo de Acceso aleatoria vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n,
                            Servicio.Log.medirTiempo(() -> accesoAleatorio(clonarListBase(listaArray.get(n), 1), n), "ArrayList"));
                    seriesLinkedList.add(n,
                            Servicio.Log.medirTiempo(() -> accesoAleatorio(clonarListBase(listaLinked.get(n), 2), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
            case 8: {
                encabezado = "Tiempo de Busqueda aleatoria vs Tamaño de la lista (N)";
                inicio = System.nanoTime();
                System.gc();
                for (int n : Servicio.Log.tamanios) {
                    seriesArrayList.add(n,
                            Servicio.Log.medirTiempo(() -> busqueda(clonarListBase(listaArray.get(n), 1), n), "ArrayList"));
                    seriesLinkedList.add(n,
                            Servicio.Log.medirTiempo(() -> busqueda(clonarListBase(listaLinked.get(n), 2), n), "LinkedList"));
                }
                fin = System.nanoTime();
                System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));
                break;
            }
        }

        dataset.addSeries(seriesArrayList);
        dataset.addSeries(seriesLinkedList);

        // Crear el gráfico de líneas
        JFreeChart chart = ChartFactory.createXYLineChart(encabezado, // Título
                "Tamaño de la lista (N)", // Eje X
                "Tiempo (ms)", // Eje Y
                dataset);

        // Obtener la leyenda del gráfico
        LegendTitle legend = chart.getLegend();

        // Crear una fuente con tamaño más grande (ej: 14 puntos)
        Font legendFont = new Font("SansSerif", Font.PLAIN, 18);
        legend.setItemFont(legendFont); // Aplicar la fuente a los ítems de la leyenda

        // Opcional: Ajustar el padding de la leyenda para mejor visualización
        legend.setPadding(10, 10, 10, 10); // (top, left, bottom, right)

        // Obtener el renderer del gráfico (asegúrate de que es un
        // XYLineAndShapeRenderer)
        XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) chart.getXYPlot().getRenderer();

        // Definir un trazo más grueso (ej: 3 pixels de ancho)
        float grosorLinea = 3.0f; // Cambia este valor según lo grueso que quieras la línea
        BasicStroke stroke = new BasicStroke(grosorLinea, // Ancho de la línea
                BasicStroke.CAP_ROUND, // Terminación redondeada
                BasicStroke.JOIN_ROUND // Unión redondeada
        );

        // Aplicar el trazo a todas las series (0: ArrayList, 1: LinkedList, etc.)
        for (int i = 0; i < dataset.getSeriesCount(); i++) {
            renderer.setSeriesStroke(i, stroke);
        }

        // Mostrar el gráfico en una ventana
        ChartFrame frame = new ChartFrame("Comparación de Listas", chart);
        frame.pack();
        frame.setVisible(true);
        graficas.add(frame);

    }
    /**
     * Titulos y botones para el menu de GUI_List
     */
    private static final JLabel titulo = new JLabel("Comparacion de tiempos de ejecucion");
    private static final JLabel titulo2 = new JLabel("Metodos");
    private static final JButton btnInicio = new JButton("Gráfico: Inserción al Inicio");
    private static final JButton btnaddFin = new JButton("Gráfico: Inserción al Final");
    private static final JButton btnaddRAndom = new JButton("Gráfico: Inserción aleatoria");
    private static final JButton btRemovefirst = new JButton("Gráfico: Eliminacion al Inicio");
    private static final JButton btRemoveLAst = new JButton("Gráfico: Eliminacion al final");
    private static final JButton btnAccessRandom = new JButton("Gráfico: Acceso aleatorio");
    private static final JButton btnBusquedaRandom = new JButton("Gráfico: Busqueda aleatorio");
    private static final JButton btnRemoveRandom = new JButton("Gráfico: Eliminacion aleatorio");
    private static final JButton Exit = new JButton("Salir");

    /**
     * Metodo que inicializa los componentes graficos desde personalizacion de
     * titulos, pantalla y se le da las acciones a los botones
     */
    public void inicializarComponentes() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, Servicio.Log.pantalla.height);
        this.setLayout(new GridLayout(15, 1));
        this.getContentPane().setBackground(Servicio.Personalizacion.colorFondo);
        this.setLocationRelativeTo(null);
        this.setLocation(Servicio.Log.pantalla.width - this.getWidth(), 0);

        titulo.setForeground(Servicio.Personalizacion.colorTxt);
        titulo.setFont(new Font("Times New Roman", Font.BOLD, 18));
        titulo2.setForeground(Servicio.Personalizacion.colorTxt);
        titulo2.setFont(new Font("Times New Roman", Font.BOLD, 18));
        this.add(titulo);
        this.add(titulo2);
        this.add(new JLabel(" "));

        btnInicio.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(1);
        });
        btnaddFin.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(2);
        });
        btnaddRAndom.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(6);
        });
        btRemovefirst.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(3);
        });
        btRemoveLAst.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(4);
        });
        btnAccessRandom.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(7);
        });
        btnBusquedaRandom.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(8);
        });
        btnRemoveRandom.addActionListener((ActionEvent e) -> {
            crearYMostrarGrafico(5);
        });
        Exit.addActionListener((ActionEvent e) -> {
            setVisible(false);
            Servicio.Personalizacion.cerrarGraficas(graficas);
            OpcEstructuras.cambioOPCOriginal();
        });

    }

    /**
     * Metodo para insertar objetos {@link Gato} al inicio. Los nombres y edades son
     * aleatorias.
     *
     * @param lista lista sobre la cual se realizara la insercion
     * @param tamaño la cantidad de objetos que recibira la lista
     */
    public static void insertarInicio(List<Gato> lista, int tamaño) {
        for (int i = 0; i < tamaño; i++) {
            lista.add(0, new Gato(Log.generarNombre(), Log.generarEdad()));
        }
    }

    /**
     * Metodo para insertar objetos {@link Gato} al final. Los nombres y edades son
     * aleatorias.
     *
     * @param lista lista sobre la cual se realizara la insercion
     * @param tamaño la cantidad de objetos que recibira la lista
     */
    public static void insertFIN(List<Gato> lista, int tamaño) {
        for (int i = 0; i < tamaño; i++) {
            lista.add(new Gato(Log.generarNombre(), Log.generarEdad()));
        }
    }
/**
 * Metodo para insertar objetos {@link Gato} de manera aleatoria.
 * Los nombres y edades son aleatorias.
 * @param lista lista sobre la cual se realizará la insercion
 * @param tamaño la cantidad de elementos que recibira la lista
 */
    public static void insertRAndom(List<Gato> lista, int tamaño) {
        lista.add(new Gato(Log.generarNombre(), Log.generarEdad()));
        lista.add(new Gato(Log.generarNombre(), Log.generarEdad()));
        for (int i = 0; i < tamaño - 2; i++) {
            lista.add(random.nextInt(0, lista.size() - 1), new Gato(Log.generarNombre(), Log.generarEdad()));
        }
    }
/**
 * Elimina objetos de tipo {@link Gato} desde el inicio de una lista existente.
 * Si la lista se vacía antes de completar la operación, el proceso se detiene.
 *
 * @param lista  lista sobre la cual se realizará la eliminación
 * @param tamaño número de elementos que se intentarán eliminar
 */
public static void removeFirst(List<Gato> lista, int tamaño) {
    for (int i = 0; i < tamaño && !lista.isEmpty(); i++) {
         lista.remove(0);
    }
   
}
/**
 * Elimina objetos de tipo {@link Gato} desde el final de una lista existente.
 * Si la lista se vacía antes de completar la operación, el proceso se detiene.
 *
 * @param lista  lista sobre la cual se realizará la eliminación
 * @param tamaño número de elementos que se intentarán eliminar
 */
    public static void removeLast(List<Gato> lista, int tamaño) {
        for (int i = 0; i < tamaño; i++) {

            try {
                lista.remove(lista.size() - 1);
            } catch (Exception e) {
                return;
            }
        }
    }
/**
 * Elimina objetos de tipo {@link Gato} aleatoriamente de una lista existente.
 * Si la lista se vacía antes de completar la operación, el proceso se detiene.
 *
 * @param lista  lista sobre la cual se realizará la eliminación
 * @param tamaño número de elementos que se intentarán eliminar
 */
    public static void removeRandom(List<Gato> lista, int tamaño) {
        for (int i = 0; i < tamaño; i++) {
            try {
                lista.remove(random.nextInt(0, lista.size() - 1));
            } catch (Exception e) {
                return;

            }
        }
    }

    /**
 * Se accede objetos de tipo Gato aleatoriamente de una lista existente,
 * mediante el indice.
 * Si la lista se vacía el proceso se detiene.
 *
 * @param lista  lista sobre la cual se realizará el acceso
 * @param tamaño número de elementos para acceder
 */
    public static void accesoAleatorio(List<Gato> lista, int tamaño) {
    if (lista.isEmpty()) return;
    for (int i = 0; i < tamaño; i++) {
        Gato gato = lista.get(random.nextInt(lista.size()));
    }
    }
/**
 * Se busca objetos de tipo {@link Gato} aleatoriamente de una lista existente mediante
 * el método contains evaluando si contiene o no ese objeto en la lista.
 * Si la lista se vacía el proceso se detiene.
 *
 * @param lista  lista sobre la cual se realizará la busqueda
 * @param tamaño número de elementos para buscar

 */
    public static void busqueda(List<Gato> lista, int tamaño) {
        for (int i = 0; i < tamaño; i++) {
            try {

                Gato gato = lista.get(random.nextInt(lista.size()));
                boolean res = lista.contains(gato);
            } catch (Exception e) {
                return;

            }
        }
    }
/**
 * Clona una lista base de objetos {@link Gato} para evitar modificar
 * la estructura original durante las pruebas de rendimiento.
 *<p>
 * Este método permite crear una copia independiente de la lista
 * según el tipo de estructura solicitado, garantizando que cada
 * medición se realice sobre los mismos datos iniciales.
 * @param list lista que se clona
 * @param n tipo de lista(ArrayList vs LinkedList)
 * @return 
 */
    private List<Gato> clonarListBase(List<Gato> list, int n) {
        switch (n) {
            case 1: {
                return new ArrayList<>(list);
            }
            case 2: {
                return new LinkedList<>(list);
            }
            default: {
                return null;
            }
        }
    }
/**
 * Crea una Lista base con sus respectivos tamaños ya definidos en 
 * la clase Personalización.
 */
    private void crearListasBase() {
        for (int n : Servicio.Log.tamanios) {
            ArrayList<Gato> auxArray = new ArrayList<>();
            LinkedList<Gato> auxLinked = new LinkedList<>();
            insertarInicio(auxArray, n);
            insertarInicio(auxLinked, n);
            listaArray.put(n, auxArray);
            listaLinked.put(n, auxLinked);

        }
    }
}
