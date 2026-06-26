package gui;

import clases.Cliente;
import clases.Producto;
import clases.Pedido;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reporte extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JTabbedPane tabbedPane;
	private JPanel pnlClientesSinPedido;
	private JPanel pnlClientesConPedido;
	private JPanel pnlProductosStockBajo;
	private JPanel pnlVentasDelDia;

	private JScrollPane scrollClientesSinPedido;
	private JScrollPane scrollClientesConPedido;
	private JScrollPane scrollProductosStockBajo;
	private JScrollPane scrollVentasDelDia;

	private JTable tblClientesSinPedido;
	private DefaultTableModel modeloClientesSinPedido;
	private JButton btnClientesSinPedido;

	private JTable tblClientesConPedido;
	private DefaultTableModel modeloClientesConPedido;
	private JButton btnClientesConPedido;

	private JTable tblProductosStockBajo;
	private DefaultTableModel modeloProductosStockBajo;
	private JButton btnProductosStockBajo;

	private JTable tblVentasDelDia;
	private DefaultTableModel modeloVentasDelDia;
	private JLabel lblTotalDia;
	private JButton btnVentasDelDia;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Reporte dialog = new Reporte();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Reporte() {
		setResizable(false);
		setTitle("Reportes");
		setBounds(100, 100, 720, 520);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		tabbedPane = new JTabbedPane();
		tabbedPane.setBounds(10, 10, 695, 470);
		tabbedPane.setBackground(new Color(254, 252, 245));
		getContentPane().add(tabbedPane);

		// Pestaña "Clientes sin pedido"
		pnlClientesSinPedido = new JPanel();
		pnlClientesSinPedido.setLayout(null);
		pnlClientesSinPedido.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Clientes sin pedido", pnlClientesSinPedido);

		modeloClientesSinPedido = new DefaultTableModel();
		modeloClientesSinPedido.addColumn("Código");
		modeloClientesSinPedido.addColumn("Nombres");
		modeloClientesSinPedido.addColumn("Apellidos");
		modeloClientesSinPedido.addColumn("DNI");
		modeloClientesSinPedido.addColumn("Celular");
		tblClientesSinPedido = new JTable(modeloClientesSinPedido);
		scrollClientesSinPedido = new JScrollPane(tblClientesSinPedido);
		scrollClientesSinPedido.setBounds(10, 10, 670, 380);
		pnlClientesSinPedido.add(scrollClientesSinPedido);

		btnClientesSinPedido = new JButton("Generar");
		btnClientesSinPedido.setBackground(new Color(46, 125, 50));
		btnClientesSinPedido.setForeground(Color.WHITE);
		btnClientesSinPedido.setOpaque(true);
		btnClientesSinPedido.setBorderPainted(false);
		btnClientesSinPedido.addActionListener(this);
		btnClientesSinPedido.setBounds(10, 400, 110, 25);
		pnlClientesSinPedido.add(btnClientesSinPedido);

		// Pestaña "Clientes con pedido activo"
		pnlClientesConPedido = new JPanel();
		pnlClientesConPedido.setLayout(null);
		pnlClientesConPedido.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Clientes con pedido activo", pnlClientesConPedido);

		modeloClientesConPedido = new DefaultTableModel();
		modeloClientesConPedido.addColumn("Código");
		modeloClientesConPedido.addColumn("Nombres");
		modeloClientesConPedido.addColumn("Apellidos");
		modeloClientesConPedido.addColumn("Nº Pedido");
		modeloClientesConPedido.addColumn("Total");
		modeloClientesConPedido.addColumn("Estado Pedido");
		tblClientesConPedido = new JTable(modeloClientesConPedido);
		scrollClientesConPedido = new JScrollPane(tblClientesConPedido);
		scrollClientesConPedido.setBounds(10, 10, 670, 380);
		pnlClientesConPedido.add(scrollClientesConPedido);

		btnClientesConPedido = new JButton("Generar");
		btnClientesConPedido.setBackground(new Color(46, 125, 50));
		btnClientesConPedido.setForeground(Color.WHITE);
		btnClientesConPedido.setOpaque(true);
		btnClientesConPedido.setBorderPainted(false);
		btnClientesConPedido.addActionListener(this);
		btnClientesConPedido.setBounds(10, 400, 110, 25);
		pnlClientesConPedido.add(btnClientesConPedido);

		// Pestaña "Productos stock bajo"
		pnlProductosStockBajo = new JPanel();
		pnlProductosStockBajo.setLayout(null);
		pnlProductosStockBajo.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Productos stock bajo", pnlProductosStockBajo);

		modeloProductosStockBajo = new DefaultTableModel();
		modeloProductosStockBajo.addColumn("Código");
		modeloProductosStockBajo.addColumn("Nombre");
		modeloProductosStockBajo.addColumn("Categoría");
		modeloProductosStockBajo.addColumn("Stock");
		modeloProductosStockBajo.addColumn("Stock Mín.");
		modeloProductosStockBajo.addColumn("Precio");
		tblProductosStockBajo = new JTable(modeloProductosStockBajo);
		scrollProductosStockBajo = new JScrollPane(tblProductosStockBajo);
		scrollProductosStockBajo.setBounds(10, 10, 670, 380);
		pnlProductosStockBajo.add(scrollProductosStockBajo);

		btnProductosStockBajo = new JButton("Generar");
		btnProductosStockBajo.setBackground(new Color(46, 125, 50));
		btnProductosStockBajo.setForeground(Color.WHITE);
		btnProductosStockBajo.setOpaque(true);
		btnProductosStockBajo.setBorderPainted(false);
		btnProductosStockBajo.addActionListener(this);
		btnProductosStockBajo.setBounds(10, 400, 110, 25);
		pnlProductosStockBajo.add(btnProductosStockBajo);

		// Pestaña "Ventas del día"
		pnlVentasDelDia = new JPanel();
		pnlVentasDelDia.setLayout(null);
		pnlVentasDelDia.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Ventas del día", pnlVentasDelDia);

		modeloVentasDelDia = new DefaultTableModel();
		modeloVentasDelDia.addColumn("Nº Pedido");
		modeloVentasDelDia.addColumn("Cliente");
		modeloVentasDelDia.addColumn("Total S/");
		modeloVentasDelDia.addColumn("Hora");
		tblVentasDelDia = new JTable(modeloVentasDelDia);
		scrollVentasDelDia = new JScrollPane(tblVentasDelDia);
		scrollVentasDelDia.setBounds(10, 10, 670, 350);
		pnlVentasDelDia.add(scrollVentasDelDia);

		lblTotalDia = new JLabel("Total Recaudado S/ 0.00");
		lblTotalDia.setBounds(10, 370, 400, 20);
		pnlVentasDelDia.add(lblTotalDia);

		btnVentasDelDia = new JButton("Generar");
		btnVentasDelDia.setBackground(new Color(46, 125, 50));
		btnVentasDelDia.setForeground(Color.WHITE);
		btnVentasDelDia.setOpaque(true);
		btnVentasDelDia.setBorderPainted(false);
		btnVentasDelDia.addActionListener(this);
		btnVentasDelDia.setBounds(10, 400, 110, 25);
		pnlVentasDelDia.add(btnVentasDelDia);
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnClientesSinPedido) {
			actionPerformedBtnClientesSinPedido(arg0);
		}
		if (arg0.getSource() == btnClientesConPedido) {
			actionPerformedBtnClientesConPedido(arg0);
		}
		if (arg0.getSource() == btnProductosStockBajo) {
			actionPerformedBtnProductosStockBajo(arg0);
		}
		if (arg0.getSource() == btnVentasDelDia) {
			actionPerformedBtnVentasDelDia(arg0);
		}
	}

	protected void actionPerformedBtnClientesSinPedido(ActionEvent arg0) {
		generarClientesSinPedido();
	}

	protected void actionPerformedBtnClientesConPedido(ActionEvent arg0) {
		generarClientesConPedido();
	}

	protected void actionPerformedBtnProductosStockBajo(ActionEvent arg0) {
		generarProductosStockBajo();
	}

	protected void actionPerformedBtnVentasDelDia(ActionEvent arg0) {
		generarVentasDelDia();
	}

	// Métodos tipo void (sin parámetros)
	private void generarClientesSinPedido() {
		modeloClientesSinPedido.setRowCount(0);
		int n = 0;
		Cliente c;
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			c = MenuPrincipal.clientes.obtener(i);
			if (c.getCodCliente() == 300000) {
				continue;
			}
			if (!MenuPrincipal.pedidos.clienteTienePedidoPendiente(c.getCodCliente())) {
				Object[] fila = { c.getCodCliente(), c.getNombres(), c.getApellidos(), c.getDni(), c.getCelular() };
				modeloClientesSinPedido.addRow(fila);
				n++;
			}
		}
		if (n == 0) {
			mensaje("No hay clientes sin pedido.");
		}
	}

	private void generarClientesConPedido() {
		modeloClientesConPedido.setRowCount(0);
		int n = 0;
		Cliente c;
		Pedido p;
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			c = MenuPrincipal.clientes.obtener(i);
			if (c.getCodCliente() == 300000) {
				continue;
			}
			for (int j = 0; j < MenuPrincipal.pedidos.tamaño(); j++) {
				p = MenuPrincipal.pedidos.obtener(j);
				if (p.getCodCliente() == c.getCodCliente() && p.getEstado() == 0) {
					Object[] fila = { c.getCodCliente(), c.getNombres(), c.getApellidos(),
							p.getNumPedido(), p.getTotal(), "Pendiente" };
					modeloClientesConPedido.addRow(fila);
					n++;
				}
			}
		}
		if (n == 0) {
			mensaje("No hay clientes con pedido activo.");
		}
	}

	private void generarProductosStockBajo() {
		modeloProductosStockBajo.setRowCount(0);
		int n = 0;
		Producto p;
		for (int i = 0; i < MenuPrincipal.productos.tamaño(); i++) {
			p = MenuPrincipal.productos.obtener(i);
			if (p.getStock() <= p.getStockMinimo()) {
				Object[] fila = { p.getCodProducto(), p.getNombre(), p.getCategoria(),
						p.getStock(), p.getStockMinimo(), p.getPrecio() };
				modeloProductosStockBajo.addRow(fila);
				n++;
			}
		}
		if (n == 0) {
			mensaje("Todos los productos tienen stock suficiente.");
		}
	}

	private void generarVentasDelDia() {
		modeloVentasDelDia.setRowCount(0);
		String hoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		double totalDia = 0;
		int n = 0;
		Pedido p;
		for (int i = 0; i < MenuPrincipal.pedidos.tamaño(); i++) {
			p = MenuPrincipal.pedidos.obtener(i);
			if (p.getEstado() == 1 && p.getFecha().equals(hoy)) {
				Object[] fila = { p.getNumPedido(), nombreCliente(p.getCodCliente()),
						String.format("%.2f", p.getTotal()), p.getHora() };
				modeloVentasDelDia.addRow(fila);
				totalDia += p.getTotal();
				n++;
			}
		}
		if (n == 0) {
			lblTotalDia.setText("No hay ventas registradas hoy.  Total Recaudado S/ 0.00");
		} else {
			lblTotalDia.setText("Total Recaudado S/ " + String.format("%.2f", totalDia));
		}
	}

	// Métodos que retornan valor
	private String nombreCliente(int codCliente) {
		if (codCliente == 300000) {
			return "Cliente General";
		}
		Cliente c = MenuPrincipal.clientes.buscar(codCliente);
		if (c != null) {
			return c.getNombres() + " " + c.getApellidos();
		}
		return "?";
	}

	// Métodos tipo void (con parámetros)
	private void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}
}
