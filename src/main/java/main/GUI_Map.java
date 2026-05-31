package main;

import Model.Gato;
import Servicio.Log;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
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
 * Esta clase es una interfaz gráfica de la estructura de datos Map donde
 * recibe hasta 100000 datos para comparar resulatos entre LinkedHashMap vs
 * HashMap vs TreeMap
 *
 */
public final class GUI_Map extends JFrame {
	int ind = 0;

	private static final Random random = new Random();
	ArrayList<HashMap<Integer, Gato>> ListHAshMap = new ArrayList<>();
	ArrayList<LinkedHashMap<Integer, Gato>> listLinkedHM = new ArrayList<>();
	ArrayList<TreeMap<Integer, Gato>> listTreeMaps = new ArrayList<>();
	private final ArrayList<ChartFrame> graficas = new ArrayList<>();
	long inicio;
	long fin;
/**
 * Constructor que inicializa {@code GUI_Map} con la personalización y 
 * lista base ya creada
 */
	public GUI_Map() {
		inicializarComponentes();
		Servicio.Personalizacion.setColorsBtn(this, Exit, btnInicio,btnInsertarRandom, btnAccessRandom, btnBusquedaRandomValor, btnBusquedaRandomKey,
				btRemovefirst);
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

		XYSeries seriesHashMap = new XYSeries("HashMap");
		XYSeries seriesLinkedHashMap = new XYSeries("LinkedHashMap");
		XYSeries seriesTreeMap = new XYSeries("TreeMap");

		switch (cual) {
		case 1:
			encabezado = "Tiempo de inserción con llave secuancial vs Tamaño de la lista (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				seriesHashMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarDataP(clonarListBase(ListHAshMap.get(ind), 1),new HashMap<Integer, Gato>(), n), "HashMap"));
				seriesLinkedHashMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarDataP(clonarListBase(listLinkedHM.get(ind), 2),new LinkedHashMap<Integer, Gato>(), n), "LinkedHashMap"));
				seriesTreeMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarDataP(clonarListBase(listTreeMaps.get(ind),3),new TreeMap<Integer, Gato>(), n), "TreeMap"));
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;
		case 2:
			encabezado = "Tiempo de inserción con Llave randomica vs Tamaño de la lista (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				seriesHashMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarData(new HashMap<Integer, Gato>(), n), "HashMap"));
				seriesLinkedHashMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarData(new LinkedHashMap<Integer, Gato>(), n), "LinkedHashMap"));
				seriesTreeMap.add(n,
						Servicio.Log.medirTiempo(() -> insertarData(new TreeMap<Integer, Gato>(), n), "TreeMap"));
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;

		case 3: {
			encabezado = "Tiempo de eliminar  vs Tamaño de la lista (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				seriesHashMap.add(n, Servicio.Log
						.medirTiempo(() -> removeData(clonarListBase(ListHAshMap.get(ind), 1), n), "HashMap"));
				seriesLinkedHashMap.add(n, Servicio.Log
						.medirTiempo(() -> removeData(clonarListBase(listLinkedHM.get(ind), 2), n), "LinkedHashMap"));
				seriesTreeMap.add(n, Servicio.Log
						.medirTiempo(() -> removeData(clonarListBase(listTreeMaps.get(ind), 3), n), "TreeMap"));
				ind++;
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
				seriesHashMap.add(n, Servicio.Log
						.medirTiempo(() -> accesoAleatorio(clonarListBase(ListHAshMap.get(ind), 1), n), "HashMap"));
				seriesLinkedHashMap.add(n, Servicio.Log.medirTiempo(
						() -> accesoAleatorio(clonarListBase(listLinkedHM.get(ind), 2), n), "LinkedHashMap"));
				seriesTreeMap.add(n, Servicio.Log
						.medirTiempo(() -> accesoAleatorio(clonarListBase(listTreeMaps.get(ind), 3), n), "TreeMap"));
				ind++;
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;
		}
		case 8: {
			encabezado = "Tiempo de Busqueda aleatoria por valor vs Tamaño de la lista (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				seriesHashMap.add(n, Servicio.Log.medirTiempo(() -> busqueda(clonarListBase(ListHAshMap.get(ind), 1), n),
						"HashMap"));
				seriesLinkedHashMap.add(n, Servicio.Log
						.medirTiempo(() -> busqueda(clonarListBase(listLinkedHM.get(ind), 2), n), "LinkedHashMap"));
				seriesTreeMap.add(n,
						Servicio.Log.medirTiempo(() -> busqueda(clonarListBase(listTreeMaps.get(ind), 3), n), "TreeMap"));
				ind++;
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;
		}
		case 4: {
			encabezado = "Tiempo de Busqueda aleatoria por Llave vs Tamaño de la lista (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				seriesHashMap.add(n, Servicio.Log.medirTiempo(() -> busquedaLLave(clonarListBase(ListHAshMap.get(ind), 1), n),
						"HashMap"));
				seriesLinkedHashMap.add(n, Servicio.Log
						.medirTiempo(() -> busquedaLLave(clonarListBase(listLinkedHM.get(ind), 2), n), "LinkedHashMap"));
				seriesTreeMap.add(n,
						Servicio.Log.medirTiempo(() -> busquedaLLave(clonarListBase(listTreeMaps.get(ind), 3), n), "TreeMap"));
				ind++;
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;
		}
		}
		ind = 0;

		dataset.addSeries(seriesHashMap);
		dataset.addSeries(seriesLinkedHashMap);
		dataset.addSeries(seriesTreeMap);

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
     * Método que inicializa los componentes graficos desde personalizacion de
     * titulos, pantalla y se le da las acciones a los botones.
     */
	public void inicializarComponentes() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(400,  Servicio.Log.pantalla.height);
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
		btnInsertarRandom.addActionListener((ActionEvent e) -> {
                    crearYMostrarGrafico(2);
                });
		btRemovefirst.addActionListener((ActionEvent e) -> {
                    crearYMostrarGrafico(3);
                });
		btnAccessRandom.addActionListener((ActionEvent e) -> {
                    crearYMostrarGrafico(7);
                });
		btnBusquedaRandomValor.addActionListener((ActionEvent e) -> {
                    crearYMostrarGrafico(8);
                });
		btnBusquedaRandomKey.addActionListener((ActionEvent e) -> {
                    crearYMostrarGrafico(4);
                });
		Exit.addActionListener((ActionEvent e) -> {
                    setVisible(false);
                    Servicio.Personalizacion.cerrarGraficas(graficas);
                    OpcEstructuras.cambioOPCOriginal();
                });

	}
/**
 *  Metodo para insertar objetos tipo {@link Gato} desde un Map auxiliar
 * @param aux   Map origen
 * @param lista Map destino
 * @param tamaño número de datos de inserción
 */
	public static void insertarDataP(Map<Integer, Gato> aux,Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i < tamaño; i++) {
			lista.put(i, aux.get(i));
		}
	}
/**
 *  Método para insertar objetos tipo {@link Gato} al final. Los nombres y edades son
 *  aleatorias.
 * @param lista
 * @param tamaño 
 */
	public static void insertarData(Map<Integer, Gato> lista, int tamaño) {
		
		for (int i = 0; i < tamaño; i++) {
			lista.put(i, new Gato(Log.generarNombre(), Log.generarEdad()));
		}
	}
/**
 * Método para insertar objetos tipo {@link Gato} aleatoriamente mediante llaves
 * asignadas randómicamente.
 * @param lista
 * @param tamaño numero de objetos a insertar
 */
	public static void insertarDataRandom(Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i < tamaño; i++) {
			lista.put(random.nextInt(tamaño), new Gato(Log.generarNombre(), Log.generarEdad()));
		}
	}
/**
 * Método para eliminar objetos {@link Gato} mediante {@code lista.remove(i)
 * @param lista
 * @param tamaño cantindad de datos a eliminar
 */
	public static void removeData(Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i - 1 < tamaño; i++) {
			try {
				lista.remove(i);
			} catch (Exception e) {
				return;
			}
		}
	}
/**
 * Método para acceder a un objeto tipo {@link Gato} mediante 
 * una llave generada randomicamente
 * @param lista
 * @param tamaño cantidad de datos a acceder
 */
	public static void accesoAleatorio(Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i < tamaño; i++) {
			try {
				Gato gato = lista.get(random.nextInt(tamaño - 1));
			} catch (Exception e) {
				return;

			}
		}
	}
/**
 * Metodo para realizar búsquedas de objetos {@code Gato}
 * utilizando {@link Map#containsValue(Object)}.
 *
 * @param lista mapa sobre el cual se realiza la búsqueda
 * @param tamaño número de accesos aleatorios
 */
	public static void busqueda(Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i < tamaño; i++) {
			Gato gt= lista.get(random.nextInt(0,tamaño-1));
			try {
				boolean res = lista.containsValue(gt);
			} catch (Exception e) {
				return;

			}
		}
	}
/**
 * Metodo para realizar búsquedas de la llave del {@link MAP}
 * utilizando {@code lista.containsKey}.
 *
 * @param lista mapa sobre el cual se realiza la búsqueda
 * @param tamaño número de accesos aleatorios
 */
	public static void busquedaLLave(Map<Integer, Gato> lista, int tamaño) {
		for (int i = 0; i < tamaño; i++) {
			try {
				boolean res = lista.containsKey(random.nextInt(0,lista.size()-1));
			} catch (Exception e) {
				return;

			}
		}
	}


	/**
 * Clona una lista base de objetos {@link Gato} para evitar modificar
 * la estructura original durante las pruebas de rendimiento.
 *<p>
 * Este método permite crear una copia independiente de {@link Map}
 * según el tipo de estructura solicitado, garantizando que cada
 * medición se realice sobre los mismos datos iniciales.
 * @param list lista que se clona
 * @param n tipo de Map(HashMap vs TreeMap vs LinkedHashMap)
 * @return 
 */

	private Map<Integer, Gato> clonarListBase(Map<Integer, Gato> list, int n) {
		switch (n) {
		case 1: {
			return new HashMap<>(list);
		}
		case 2: {
			return new Hashtable<>(list);
		}
		case 3: {
			return new TreeMap<>(list);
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
			HashMap<Integer, Gato> auxHashMap = new HashMap<>();
			TreeMap<Integer, Gato> auxTreeMap = new TreeMap<>();
			LinkedHashMap<Integer, Gato> auxHashTable = new LinkedHashMap<>();

			insertarData(auxHashMap, n);
			insertarData(auxTreeMap, n);
			insertarData(auxHashTable, n);

			ListHAshMap.add(auxHashMap);
			listTreeMaps.add(auxTreeMap);
			listLinkedHM.add(auxHashTable);

		}
	}

//Variables / Componentes
	private final static JLabel titulo = new JLabel("Comparacion de tiempos de ejecucion");
	private final static JLabel titulo2 = new JLabel("Metodos");
	private final static JButton btnInicio = new JButton("Gráfico: Inserción ");
	private final static JButton btnInsertarRandom = new JButton("Gráfico: Inserción con llave Randomica ");
	private final static JButton btRemovefirst = new JButton("Gráfico: Eliminacion");
	private final static JButton btnAccessRandom = new JButton("Gráfico: Acceso aleatorio");
	private final static JButton btnBusquedaRandomValor = new JButton("Gráfico: Busqueda aleatoria por valor");
	private final static JButton btnBusquedaRandomKey = new JButton("Gráfico: Busqueda aleatoria por llave");
	private final static JButton Exit = new JButton("Salir");
	
}
