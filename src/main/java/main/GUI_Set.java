package main;

import Model.Gato;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
/**
 * Esta clase es una interfaz gráfica de la estructura de datos {@link Set} donde
 * recibe hasta 100000 datos para comparar resulatos entre HashSet vs
 * Treeset
 *
 */
public final class GUI_Set extends JFrame {
	private static final Random random = new Random();
	private static int contador = 0;
	private final ArrayList<HashSet<Gato>> listHashSet = new ArrayList<>();
	private final ArrayList<TreeSet<Gato>> listTreeSet = new ArrayList<>();
	private final ArrayList<ChartFrame> graficas = new ArrayList<>();
	private int ind = 0;
	long inicio;
	long fin;
    /**
     * Constructor de {@link GUI_Set}, se inicializan componentes y los botones para
     * seleccionar que tipo de comparacion/metodo usar
     */
	public GUI_Set() {
		inicializarComponentes();
		this.add(titulo);
		this.add(titulo2);
		this.add(new JLabel(" "));
		Servicio.Personalizacion.setColorsBtn(this, Exit, btnInsertar, btnEliminar, btnBuscar);
		crearListasBase();
	}
  /**
     * Método donde a traves de un switch se crea y muestra el gráfico de lineas
     * dependiendo del tipo de metodo seleccionado para comparar, recibiendo
     * diferentes tamaños hasta 100000
     *
     * @param cual
     */
	private void crearGrafico(int cual) {
		Set<Gato> wpSet = new HashSet<>();
		for (int i = 0; i < 10000; i++) {
			wpSet.add(new Gato("Gato_" + i, i));
		}
		System.gc(); // Para el garbage collector
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {

		}
		String encabezado = "";
		XYSeriesCollection dataset = new XYSeriesCollection();

		XYSeries hashSetSeries = new XYSeries("HashSet");
		XYSeries treeSetSeries = new XYSeries("TreeSet");

		switch (cual) {
		case 1: // Inserción
			encabezado = "Tiempo de Insercion vs Tamaño del Set (N)";
			inicio = System.nanoTime();
			for (int n : Servicio.Log.tamanios) {
				hashSetSeries.add(n, Servicio.Log.medirTiempo(() -> insertar(new HashSet<>(), n), "HashSet"));
				treeSetSeries.add(n, Servicio.Log.medirTiempo(() -> insertar(new TreeSet<>(), n), "TreeSet"));
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;

		case 2: // Eliminación
			encabezado = "Tiempo de Eliminacion vs Tamaño del Set (N)";
			inicio = System.nanoTime();
			for (int n : Servicio.Log.tamanios) {
				hashSetSeries.add(n,
						Servicio.Log.medirTiempo(() -> eliminar(clonarListBase(listHashSet.get(ind), 1), n), "HashSet"));
				treeSetSeries.add(n,
						Servicio.Log.medirTiempo(() -> eliminar(clonarListBase(listTreeSet.get(ind), 3), n), "TreeSet"));
				ind++;
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;

		case 4:
			encabezado = "Tiempo de Busqueda vs Tamaño del Set (N)";
			inicio = System.nanoTime();
			System.gc();
			for (int n : Servicio.Log.tamanios) {
				hashSetSeries.add(n,
						Servicio.Log.medirTiempo(() -> buscar(clonarListBase(listHashSet.get(ind), 1), n), "HashSet"));
				treeSetSeries.add(n,
						Servicio.Log.medirTiempo(() -> buscar(clonarListBase(listTreeSet.get(ind), 3), n), "TreeSet"));
				ind++;
			}
			fin = System.nanoTime();
			System.out.println("Tiempo de ejecucion : " + ((long) ((fin - inicio) / 1e6)));

			break;
		}
		ind = 0;
		dataset.addSeries(hashSetSeries);
		dataset.addSeries(treeSetSeries);

		JFreeChart chart = ChartFactory.createXYLineChart(encabezado, "Tamaño del Set (N)", "Tiempo (ms)", dataset,
				PlotOrientation.VERTICAL, true, true, false);

		Servicio.Personalizacion.personalizarGrafico(chart);

		ChartFrame frame = new ChartFrame("Comparación de Sets", chart);
		frame.pack();
		frame.setVisible(true);
		graficas.add(frame);
	}
/**
 * Metodo que inserta los objetos {@link Gato}, no sigue orden
 * @param set Tipo de estructura de {@link Set}
 * @param n  numero de elementos a insertar
 */
	private static void insertar(Set<Gato> set, int n) {
		for (int i = 0; i < n; i++) {
			set.add(new Gato(generarNombre(), i));
		}
	}
/**
 * Metodo que elimina los objetos {@link Gato} mediante una copia
 * @param set Tipo de estructura de {@link Set}
 * @param n  
 */
	private static void eliminar(Set<Gato> set, int n) {
		Set<Gato> copia = set.stream().collect(Collectors.toSet());

		for (Gato gato : copia) {
			set.remove(gato);
		}
	}
/**
 * Metodo que busca los objetos {@link Gato} mediante una {@link List} para acceder a un indice
 * si esta vacia no devuelve nada 
 * @param set Tipo de estructura de {@link Set}
 * @param n  numero de busqeudas a realizar
 */
	private static void buscar(Set<Gato> set, int n) {
		List<Gato> elementos = new ArrayList<>(set);
		if (elementos.isEmpty())return;
		for (int i = 0; i < n; i++) {
			Gato gatoBuscar = elementos.get(random.nextInt(elementos.size()));
			boolean encontrado = set.contains(gatoBuscar);
			if (encontrado) {}
		}	}

	private static final JLabel titulo = new JLabel("Comparacion de tiempos de ejecucion");
	private static final JLabel titulo2 = new JLabel("Metodos");
	private static final JButton btnInsertar = new JButton("Gráfico Comparativo: Insertar");
	private static final JButton btnBuscar = new JButton("Gráfico Comparativo: Buscar");
	private static final JButton btnEliminar = new JButton("Gráfico Comparativo: Eliminar");
	private static final JButton Exit = new JButton("Salir");

     /**
     * Metodo que inicializa los componentes graficos desde personalizacion de
     * titulos, pantalla y se le da las acciones a los botones
     */
	public void inicializarComponentes() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(400, Servicio.Log.pantalla.height);
		this.setLayout(new GridLayout(10, 1));
		this.getContentPane().setBackground(Servicio.Personalizacion.colorFondo);
		this.setLocationRelativeTo(null);
		this.setLocation(Servicio.Log.pantalla.width - this.getWidth(), 0);

		titulo.setForeground(Servicio.Personalizacion.colorTxt);
		titulo.setFont(new Font("Times New Roman", Font.BOLD, 18));
		titulo2.setForeground(Servicio.Personalizacion.colorTxt);
		titulo2.setFont(new Font("Times New Roman", Font.BOLD, 18));

		btnInsertar.addActionListener((ActionEvent e) -> {
                    crearGrafico(1);
                });

		btnBuscar.addActionListener((ActionEvent e) -> {
                    crearGrafico(4);
                });

		btnEliminar.addActionListener((ActionEvent e) -> {
                    crearGrafico(2);
                });

		Exit.setBackground(Color.RED);
		Exit.addActionListener((ActionEvent e) -> {
                    setVisible(false);
                    Servicio.Personalizacion.cerrarGraficas(graficas);
                    OpcEstructuras.cambioOPCOriginal();
                });
	}
/**
 * Metodo exclusivo para {@link Set} ya que no permite duplicados 
 * para generar nombre
 * @return 
 */
	public static String generarNombre() {
		return Servicio.Log.NOMBRES_GATOS.get(random.nextInt(Servicio.Log.NOMBRES_GATOS.size())) + " : " + contador++;
	}

        /**
 * Crea una Lista base con sus respectivos tamaños ya definidos en 
 * la clase Personalización.
 */
	private void crearListasBase() {
		for (int n : Servicio.Log.tamanios) {
			HashSet<Gato> auxHashSet = new HashSet<>();
			TreeSet<Gato> auxTreeSet = new TreeSet<>();

			insertar(auxHashSet, n);
			insertar(auxTreeSet, n);

			listHashSet.add(auxHashSet);
			listTreeSet.add(auxTreeSet);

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
 * @param n tipo de lista(HashSet vs TreeSet)
 * @return 
 */
	private Set<Gato> clonarListBase(Set<Gato> list, int n) {
		switch (n) {
		case 1: {
			return new HashSet<>(list);
		}
		case 3: {
			return new TreeSet<>(list);
		}

		default: {
			return null;
		}
		}
	}
}

