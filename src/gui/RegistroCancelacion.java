package gui;

import clases.Cancelacion;
import clases.Pedido;
import clases.Producto;
import clases.ItemPedido;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RegistroCancelacion extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JPanel pnlDatos;
	private JLabel lblNumCancelacion;
	private JLabel lblFecha;
	private JLabel lblHora;
	private JLabel lblNumPedido;
	private JLabel lblMotivo;
	private JTextField txtNumCancelacion;
	private JTextField txtFecha;
	private JTextField txtHora;
	private JTextField txtNumPedido;
	private JTextField txtMotivo;
	private JTextArea areaPedido;
	private JScrollPane scrollArea;
	private JButton btnBuscar;
	private JButton btnRegistrar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JScrollPane scrollPane;
	private JTable tblCancelaciones;
	private DefaultTableModel modelo;

	private Pedido pedidoEncontrado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			RegistroCancelacion dialog = new RegistroCancelacion();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public RegistroCancelacion() {
		setResizable(false);
		setTitle("Registro | Cancelación");
		setBounds(100, 100, 810, 560);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		pnlDatos = new JPanel();
		pnlDatos.setBorder(new TitledBorder("Datos de la Cancelación"));
		pnlDatos.setBounds(10, 10, 775, 250);
		pnlDatos.setLayout(null);
		pnlDatos.setBackground(new Color(254, 252, 245));
		getContentPane().add(pnlDatos);

		lblNumCancelacion = new JLabel("Nº Cancelación");
		lblNumCancelacion.setBounds(10, 25, 100, 23);
		pnlDatos.add(lblNumCancelacion);
		txtNumCancelacion = new JTextField();
		txtNumCancelacion.setEditable(false);
		txtNumCancelacion.setBounds(115, 25, 90, 23);
		pnlDatos.add(txtNumCancelacion);

		lblFecha = new JLabel("Fecha");
		lblFecha.setBounds(230, 25, 50, 23);
		pnlDatos.add(lblFecha);
		txtFecha = new JTextField();
		txtFecha.setEditable(false);
		txtFecha.setBounds(280, 25, 90, 23);
		pnlDatos.add(txtFecha);

		lblHora = new JLabel("Hora");
		lblHora.setBounds(390, 25, 40, 23);
		pnlDatos.add(lblHora);
		txtHora = new JTextField();
		txtHora.setEditable(false);
		txtHora.setBounds(430, 25, 90, 23);
		pnlDatos.add(txtHora);

		lblNumPedido = new JLabel("Nº Pedido");
		lblNumPedido.setBounds(10, 55, 100, 23);
		pnlDatos.add(lblNumPedido);
		txtNumPedido = new JTextField();
		txtNumPedido.setBounds(115, 55, 90, 23);
		pnlDatos.add(txtNumPedido);

		btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(0, 121, 107));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setOpaque(true);
		btnBuscar.setBorderPainted(false);
		btnBuscar.addActionListener(this);
		btnBuscar.setBounds(220, 55, 90, 23);
		pnlDatos.add(btnBuscar);

		scrollArea = new JScrollPane();
		scrollArea.setBounds(10, 90, 755, 80);
		pnlDatos.add(scrollArea);
		areaPedido = new JTextArea();
		areaPedido.setEditable(false);
		scrollArea.setViewportView(areaPedido);

		lblMotivo = new JLabel("Motivo");
		lblMotivo.setBounds(10, 180, 60, 23);
		pnlDatos.add(lblMotivo);
		txtMotivo = new JTextField();
		txtMotivo.setBounds(75, 180, 690, 23);
		pnlDatos.add(txtMotivo);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBackground(new Color(46, 125, 50));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setOpaque(true);
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(10, 215, 180, 23);
		pnlDatos.add(btnRegistrar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBackground(new Color(198, 40, 40));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setOpaque(true);
		btnEliminar.setBorderPainted(false);
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(200, 215, 180, 23);
		pnlDatos.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBackground(new Color(100, 110, 120));
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setOpaque(true);
		btnLimpiar.setBorderPainted(false);
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(390, 215, 180, 23);
		pnlDatos.add(btnLimpiar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 270, 775, 235);
		getContentPane().add(scrollPane);

		tblCancelaciones = new JTable();
		tblCancelaciones.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblCancelaciones);

		modelo = new DefaultTableModel();
		modelo.addColumn("Nº CANCELACIÓN");
		modelo.addColumn("Nº PEDIDO");
		modelo.addColumn("MOTIVO");
		modelo.addColumn("FECHA");
		modelo.addColumn("HORA");
		tblCancelaciones.setModel(modelo);

		ajustarAnchoColumnas();
		nuevaCancelacion();
		listar();
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnBuscar) {
			actionPerformedBtnBuscar(arg0);
		}
		if (arg0.getSource() == btnRegistrar) {
			actionPerformedBtnRegistrar(arg0);
		}
		if (arg0.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(arg0);
		}
		if (arg0.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(arg0);
		}
	}

	protected void actionPerformedBtnBuscar(ActionEvent arg0) {
		int num;
		try {
			num = leerNumPedido();
		} catch (NumberFormatException e) {
			error("El Nº PEDIDO debe ser numérico", txtNumPedido);
			return;
		}

		Pedido ped = MenuPrincipal.pedidos.buscar(num);
		if (ped == null) {
			mensaje("El pedido no existe.");
			areaPedido.setText("");
			pedidoEncontrado = null;
			return;
		}
		if (ped.getEstado() != 0) {
			mensaje("Solo se pueden cancelar pedidos pendientes.");
			areaPedido.setText("");
			pedidoEncontrado = null;
			return;
		}

		pedidoEncontrado = ped;
		mostrarPedido(ped);
	}

	protected void actionPerformedBtnRegistrar(ActionEvent arg0) {
		if (pedidoEncontrado == null) {
			mensaje("Busque primero un pedido válido.");
			return;
		}
		if (pedidoEncontrado.getEstado() != 0) {
			mensaje("El pedido ya no está pendiente.");
			return;
		}
		String motivo = leerMotivo();
		if (motivo.isBlank() || motivo.isEmpty()) {
			error("Ingrese un MOTIVO", txtMotivo);
			return;
		}

		// Repone el stock de los productos del pedido cancelado
		Producto prod;
		ItemPedido it;
		for (int i = 0; i < pedidoEncontrado.getItems().size(); i++) {
			it = pedidoEncontrado.getItems().get(i);
			prod = MenuPrincipal.productos.buscar(it.getCodProducto());
			if (prod != null) {
				prod.setStock(prod.getStock() + it.getCantidad());
			}
		}

		pedidoEncontrado.setEstado(2);

		int numCanc = MenuPrincipal.cancelaciones.numeroCorrelativo();
		Cancelacion canc = new Cancelacion(numCanc, pedidoEncontrado.getNumPedido(),
				motivo, txtFecha.getText(), txtHora.getText());
		MenuPrincipal.cancelaciones.adicionar(canc);

		MenuPrincipal.cancelaciones.grabarCancelaciones();
		MenuPrincipal.pedidos.grabarPedidos();
		MenuPrincipal.productos.grabarProductos();

		listar();
		nuevaCancelacion();
		mensaje("Cancelación registrada. Nº " + numCanc);
	}

	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		int fila = tblCancelaciones.getSelectedRow();
		if (fila == -1) {
			mensaje("Seleccione una cancelación de la tabla.");
			return;
		}

		int ok = confirmar("¿ Desea eliminar esta cancelación y reactivar el pedido ?");
		if (ok != JOptionPane.YES_OPTION) {
			return;
		}

		Cancelacion canc = MenuPrincipal.cancelaciones.obtener(fila);
		Pedido ped = MenuPrincipal.pedidos.buscar(canc.getNumPedido());

		// Si el pedido existe, verifica que haya stock para reactivarlo
		Producto prod;
		ItemPedido it;
		if (ped != null) {
			for (int i = 0; i < ped.getItems().size(); i++) {
				it = ped.getItems().get(i);
				prod = MenuPrincipal.productos.buscar(it.getCodProducto());
				if (prod != null && prod.getStock() < it.getCantidad()) {
					mensaje("No hay stock suficiente para reactivar el pedido (producto "
							+ it.getCodProducto() + ").");
					return;
				}
			}
			// Descuenta de nuevo el stock y reactiva el pedido
			for (int i = 0; i < ped.getItems().size(); i++) {
				it = ped.getItems().get(i);
				prod = MenuPrincipal.productos.buscar(it.getCodProducto());
				if (prod != null) {
					prod.setStock(prod.getStock() - it.getCantidad());
				}
			}
			ped.setEstado(0);
		}

		MenuPrincipal.cancelaciones.eliminar(canc);

		MenuPrincipal.cancelaciones.grabarCancelaciones();
		MenuPrincipal.pedidos.grabarPedidos();
		MenuPrincipal.productos.grabarProductos();

		listar();
		mensaje("Cancelación eliminada. Pedido reactivado.");
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		tblCancelaciones.clearSelection();
		nuevaCancelacion();
	}

	// Métodos tipo void (sin parámetros)
	private void ajustarAnchoColumnas() {
		TableColumnModel tcm = tblCancelaciones.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(18)); // num cancelacion
		tcm.getColumn(1).setPreferredWidth(anchoColumna(15)); // num pedido
		tcm.getColumn(2).setPreferredWidth(anchoColumna(37)); // motivo
		tcm.getColumn(3).setPreferredWidth(anchoColumna(15)); // fecha
		tcm.getColumn(4).setPreferredWidth(anchoColumna(15)); // hora
	}

	private void nuevaCancelacion() {
		txtNumCancelacion.setText("" + MenuPrincipal.cancelaciones.numeroCorrelativo());
		txtFecha.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		txtHora.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
		txtNumPedido.setText("");
		txtMotivo.setText("");
		areaPedido.setText("");
		pedidoEncontrado = null;
	}

	private void listar() {
		modelo.setRowCount(0);
		Cancelacion x;
		for (int i = 0; i < MenuPrincipal.cancelaciones.tamaño(); i++) {
			x = MenuPrincipal.cancelaciones.obtener(i);
			Object[] fila = { x.getNumCancelacion(),
					x.getNumPedido(),
					x.getMotivo(),
					x.getFecha(),
					x.getHora() };
			modelo.addRow(fila);
		}
	}

	// Métodos tipo void (con parámetros)
	private void mostrarPedido(Pedido ped) {
		String texto = "Pedido Nº " + ped.getNumPedido()
				+ "  |  Cliente: " + ped.getCodCliente()
				+ "  |  Total: S/ " + String.format("%.2f", ped.getTotal())
				+ "\nFecha: " + ped.getFecha() + " " + ped.getHora()
				+ "\nItems:\n";
		Producto prod;
		ItemPedido it;
		String nombre;
		for (int i = 0; i < ped.getItems().size(); i++) {
			it = ped.getItems().get(i);
			prod = MenuPrincipal.productos.buscar(it.getCodProducto());
			if (prod != null) {
				nombre = prod.getNombre();
			} else {
				nombre = "?";
			}
			texto = texto + "  - " + nombre
					+ " x" + it.getCantidad()
					+ " = S/ " + String.format("%.2f", it.getSubtotal()) + "\n";
		}
		areaPedido.setText(texto);
	}

	private void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}

	private void error(String s, JTextField txt) {
		mensaje(s);
		txt.setText("");
		txt.requestFocus();
	}

	// Métodos que retornan valor
	private int leerNumPedido() {
		return Integer.parseInt(txtNumPedido.getText().trim());
	}

	private String leerMotivo() {
		return txtMotivo.getText().trim();
	}

	private int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}

	private int confirmar(String s) {
		return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
	}
}
