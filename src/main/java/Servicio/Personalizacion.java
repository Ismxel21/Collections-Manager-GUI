/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicio;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.chart.title.LegendTitle;

/**
 *Esta clase se encarga de definir la personalizacion gráfica, y contiene
 * métodos que se relacionan a lo mismo.
 * 
 */
public final class Personalizacion {
    	public static final Color colorFondo = new Color(11, 11, 0);
	public static final Color colorTxt = new Color(199, 199, 183);
	public static final Color colorDegra= new Color(10, 11, 88);
	/**
         * Método que le asigna los colores a los botones del {@code JFrame }
         * @param ptn   la pantalla {@code JFrame}
         * @param btnSalir  
         * @param list  
         */
	public static void setColorsBtn(JFrame ptn, JButton btnSalir, JButton... list) {
		for (int i = 0; i < list.length; i++) {

			list[i].setBackground(new Color(colorDegra.getRed() - (i ), colorDegra.getGreen()- (i ), colorDegra.getBlue()- (i * 4)));
			list[i].setForeground(Color.white);
			list[i].setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
			list[i].setPreferredSize(new Dimension(ptn.getWidth() - 50, 40));
			list[i].setFont(new Font("Arial", Font.BOLD, 14));
			list[i].setFocusPainted(false);
			ptn.add(list[i]);
		}
		for (int i = 0; i < list.length; i++) {
			list[i].setPreferredSize(new Dimension(ptn.getWidth() - 50, 40));
		}
		ptn.add(new JLabel(" "));
		btnSalir.setBackground(new Color(153, 33, 4));
		btnSalir.setForeground(Color.white);
		btnSalir.setFont(new Font("Arial", Font.BOLD, 14));
		ptn.add(btnSalir);

	}
        /**
         * Método que le asigna los colores a los botones del {@code JPanel }
         * @param ptn   la pantalla {@code JPanel}
         * @param btnSalir  
         * @param list  
         */
	public static void setColorsBtn(JPanel ptn, JButton btnSalir, JButton... list) {
		for (int i = 0; i < list.length; i++) {

			list[i].setBackground(new Color(colorDegra.getRed() - (i ), colorDegra.getGreen()- (i ), colorDegra.getBlue()- (i * 4)));
			list[i].setForeground(Color.white);
			list[i].setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
			list[i].setPreferredSize(new Dimension(ptn.getWidth() - 50, 40));
			list[i].setFont(new Font("Arial", Font.BOLD, 14));
			list[i].setFocusPainted(false);
			ptn.add(list[i]);
		}
		for (int i = 0; i < list.length; i++) {
			list[i].setPreferredSize(new Dimension(ptn.getWidth() - 50, 40));
		}
		ptn.add(new JLabel(" "));
		btnSalir.setBackground(new Color(153, 33, 4));
		btnSalir.setForeground(Color.white);
		btnSalir.setFont(new Font("Arial", Font.BOLD, 14));
		ptn.add(btnSalir);

	}
        
        /**
         * Metodo que se utiliza para personalizar el grafico de las estructura de datos
         * 
         * @param chart 
         */
        	public static void personalizarGrafico(JFreeChart chart) {
		LegendTitle legend = chart.getLegend();
		legend.setItemFont(new Font("SansSerif", Font.PLAIN, 16));

		XYLineAndShapeRenderer renderer = (XYLineAndShapeRenderer) chart.getXYPlot().getRenderer();

		float grosorLinea = 3.0f;
		BasicStroke stroke = new BasicStroke(grosorLinea, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
		for (int i = 0; i < chart.getXYPlot().getDataset().getSeriesCount(); i++) {
			renderer.setSeriesStroke(i, stroke);
			renderer.setSeriesShapesVisible(i, false);
		}
	}
	
        /**
         * metodo para cerrar la ventana de la gráfica que contiene 
         * la comparación de las estructuras de datos.
         * @param list 
         */
	public static  void cerrarGraficas(ArrayList<ChartFrame> list) {
		list.forEach((c)->c.dispose());
	}
        
}
