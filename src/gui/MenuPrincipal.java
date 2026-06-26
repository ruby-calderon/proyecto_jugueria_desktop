package gui;

import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import arreglos.ArregloClientes;
import arreglos.ArregloProductos;
import arreglos.ArregloPedidos;
import arreglos.ArregloCancelaciones;

public class MenuPrincipal extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	// Colecciones globales compartidas por todas las ventanas
	public static final ArregloClientes clientes = new ArregloClientes();
	public static final ArregloProductos productos = new ArregloProductos();
	public static final ArregloPedidos pedidos = new ArregloPedidos();
	public static final ArregloCancelaciones cancelaciones = new ArregloCancelaciones();

	private JMenuBar barra;
	private JMenu menuArchivo;
	private JMenu menuMant;
	private JMenu menuReg;
	private JMenu menuCon;
	private JMenu menuRep;
	private JMenu menuAyuda;
	private JMenuItem itmSalir;
	private JMenuItem itmClientes;
	private JMenuItem itmProductos;
	private JMenuItem itmPedidos;
	private JMenuItem itmCancel;
	private JMenuItem itmConsultas;
	private JMenuItem itmReportes;
	private JMenuItem itmAcerca;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuPrincipal() {
		setTitle("Juguería Sabor Tropical - Sistema de Gestión");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 450);

		JPanel fondo = new JPanel() {
			private static final long serialVersionUID = 1L;
			private Image imagen = new ImageIcon("src/imagenes/fondo.png").getImage();

			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (imagen != null) {
					int imgWidth = imagen.getWidth(this);
					int imgHeight = imagen.getHeight(this);
					if (imgWidth > 0 && imgHeight > 0) {
						double panelAspect = (double) getWidth() / getHeight();
						double imgAspect = (double) imgWidth / imgHeight;

						int x = 0, y = 0, w = getWidth(), h = getHeight();
						if (panelAspect > imgAspect) {
							h = (int) (getWidth() / imgAspect);
							y = (getHeight() - h) / 2;
						} else {
							w = (int) (getHeight() * imgAspect);
							x = (getWidth() - w) / 2;
						}
						g.drawImage(imagen, x, y, w, h, this);
					}
				}
			}
		};

		setContentPane(fondo);
		fondo.setLayout(null);

		barra = new JMenuBar();
		setJMenuBar(barra);

		menuArchivo = new JMenu("Archivo");
		barra.add(menuArchivo);
		itmSalir = new JMenuItem("Salir");
		itmSalir.addActionListener(this);
		menuArchivo.add(itmSalir);

		menuMant = new JMenu("Mantenimiento");
		barra.add(menuMant);
		itmClientes = new JMenuItem("Clientes");
		itmClientes.addActionListener(this);
		menuMant.add(itmClientes);
		itmProductos = new JMenuItem("Productos");
		itmProductos.addActionListener(this);
		menuMant.add(itmProductos);

		menuReg = new JMenu("Registro");
		barra.add(menuReg);
		itmPedidos = new JMenuItem("Pedidos");
		itmPedidos.addActionListener(this);
		menuReg.add(itmPedidos);
		itmCancel = new JMenuItem("Cancelaciones");
		itmCancel.addActionListener(this);
		menuReg.add(itmCancel);

		menuCon = new JMenu("Consulta");
		barra.add(menuCon);
		itmConsultas = new JMenuItem("Consultas");
		itmConsultas.addActionListener(this);
		menuCon.add(itmConsultas);

		menuRep = new JMenu("Reporte");
		barra.add(menuRep);
		itmReportes = new JMenuItem("Reportes");
		itmReportes.addActionListener(this);
		menuRep.add(itmReportes);

		menuAyuda = new JMenu("Ayuda");
		barra.add(menuAyuda);
		itmAcerca = new JMenuItem("Acerca De");
		itmAcerca.addActionListener(this);
		menuAyuda.add(itmAcerca);

		cargarDatos();
	}

	// Carga inicial: lee los archivos a memoria una sola vez
	private void cargarDatos() {
		clientes.cargarClientes();
		clientes.verificarClienteGeneral();
		productos.cargarProductos();
		pedidos.cargarPedidos();
		cancelaciones.cargarCancelaciones();
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == itmSalir) {
			actionPerformedItmSalir(e);
		}
		if (e.getSource() == itmClientes) {
			actionPerformedItmClientes(e);
		}
		if (e.getSource() == itmProductos) {
			actionPerformedItmProductos(e);
		}
		if (e.getSource() == itmPedidos) {
			actionPerformedItmPedidos(e);
		}
		if (e.getSource() == itmCancel) {
			actionPerformedItmCancel(e);
		}
		if (e.getSource() == itmConsultas) {
			actionPerformedItmConsultas(e);
		}
		if (e.getSource() == itmReportes) {
			actionPerformedItmReportes(e);
		}
		if (e.getSource() == itmAcerca) {
			actionPerformedItmAcerca(e);
		}
	}

	protected void actionPerformedItmClientes(ActionEvent e) {
		MantenimientoClientes v = new MantenimientoClientes();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmProductos(ActionEvent e) {
		MantenimientoProductos v = new MantenimientoProductos();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmPedidos(ActionEvent e) {
		RegistroPedidos v = new RegistroPedidos();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmCancel(ActionEvent e) {
		RegistroCancelacion v = new RegistroCancelacion();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmConsultas(ActionEvent e) {
		ConsultaGeneral v = new ConsultaGeneral();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmReportes(ActionEvent e) {
		Reporte v = new Reporte();
		v.setLocationRelativeTo(this);
		v.setVisible(true);
	}

	protected void actionPerformedItmAcerca(ActionEvent e) {
		AcercaDe acercaDe = new AcercaDe();
		acercaDe.setLocationRelativeTo(this);
		acercaDe.setVisible(true);
	}

	protected void actionPerformedItmSalir(ActionEvent e) {
		System.exit(0);
	}
}
