package main;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
/**
 *Proyecto comparador visual de estructuras de datos.
 * 
 * Desarrollo basado en prácticas realizadas en clase,
 * extendido y adaptado por Austin Ojeda.
 *
 * Esta clase contiene la personalizacion y el menu principal con el que 
 * arranca el porgrama
 * @author Austin Ojeda
 * 
 */
public class OpcEstructuras {
	private static final PanelConDegradado fond = new PanelConDegradado();

	private static final JFrame Fondo = new JFrame();
	private static final PanelConDegradado OpcInicio = new PanelConDegradado();
	private static final JLabel lblTitulo = new JLabel("Bienvenido/a");
	private static final JLabel lbl2 = new JLabel("Seleccione el tipo de estructura:");
	private static final JButton btnList = new JButton("List");
	private static final JButton btnSet = new JButton("Set");
	private static final JButton btnMAp = new JButton("Map");
	private static final JButton btnSalir = new JButton("Salir");

	static GUI_LIst ptnList = new GUI_LIst();
	static GUI_Map ptnMap = new GUI_Map();
	static GUI_Set ptnSet = new GUI_Set();

	private static void inicializarJframe() {

		inicializarComponentes();

		setLAbelBtn(lblTitulo, lbl2);
		OpcInicio.add(new JLabel(" "));
		Servicio.Personalizacion.setColorsBtn(OpcInicio, btnSalir, btnList, btnMAp, btnSet);
		Fondo.add(OpcInicio);

	}

	private static void inicializarComponentes() {
		OpcInicio.setSize(300, 450);
		OpcInicio.setLayout(new GridLayout(9, 1));
		OpcInicio.setBackground(Servicio.Personalizacion.colorFondo);
		OpcInicio.setBorder(new LineBorder(new Color(33, 33, 33), 3, true));
		btnSalir.addActionListener((ActionEvent e) -> {
                    System.exit(0);
                });
		btnList.addActionListener((ActionEvent e) -> {
                    ptnList.setVisible(true);
                    ptnMap.setVisible(false);
                    cambioOPC();
                });

		btnMAp.addActionListener((ActionEvent e) -> {
                    ptnMap.setVisible(true);
                    ptnList.setVisible(false);
                    cambioOPC();
                });
		btnSet.addActionListener((ActionEvent e) -> {
                    ptnSet.setVisible(true);
                    ptnMap.setVisible(false);
                    ptnList.setVisible(false);
                    cambioOPC();
                });
		Fondo.setContentPane(fond);
		Fondo.setLayout(null);
		Fondo.setSize(Servicio.Log.pantalla);
		Fondo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Fondo.setVisible(true);
		OpcInicio.setLocation((Fondo.getWidth() - OpcInicio.getWidth()) / 2,
				(Fondo.getHeight() - OpcInicio.getHeight()) / 2);
	}

	public static void main(String[] args) {

		inicializarJframe();
		OpcInicio.setVisible(true);
	}

	private static void setLAbelBtn(JLabel... list) {
            for (JLabel list1 : list) {
                list1.setForeground(Servicio.Personalizacion.colorTxt);
                list1.setFont(new Font("Arial", Font.BOLD, 18));
                OpcInicio.add(list1);
            }

	}

	private static void cambioOPC() {
		OpcInicio.setLocation((Fondo.getWidth() - OpcInicio.getWidth()), (Fondo.getHeight() - OpcInicio.getHeight()));
	}

	public static void cambioOPCOriginal() {
		OpcInicio.setLocation((Fondo.getWidth() - OpcInicio.getWidth()) / 2,
				(Fondo.getHeight() - OpcInicio.getHeight()) / 2);
	}
//_________________________________________________________

	static class PanelConDegradado extends JPanel {

		private Color colorInicio = Servicio.Personalizacion.colorDegra;
		private Color colorFin = new Color(0, 0, 0);

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);

			Graphics2D g2d = (Graphics2D) g.create();
			GradientPaint gradiente = new GradientPaint(getWidth(), 0, colorInicio, getWidth(), getHeight(), colorFin);

			g2d.setPaint(gradiente);
			g2d.fillRect(0, 0, getWidth(), getHeight());
			g2d.dispose();
		}

		public void setColores(Color inicio, Color fin) {
			this.colorInicio = inicio;
			this.colorFin = fin;
			repaint();
		}
	}

}
