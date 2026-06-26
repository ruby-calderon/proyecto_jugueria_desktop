package gui;

import clases.Cliente;
import clases.Producto;
import clases.Pedido;
import clases.ItemPedido;
import clases.Cancelacion;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import javax.swing.ListSelectionModel;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;

public class ConsultaGeneral extends JDialog implements ActionListener, MouseListener {

	private static final long serialVersionUID = 1L;

	private JTabbedPane tabbedPane;

	// Pestaña Cliente
	private JPanel pnlCliente;
	private JLabel lblCodCliente;
	private JTextField txtCodCliente;
	private JButton btnBuscarCliente;
	private JTextArea areaCliente;
	private JLabel lblPedidoCliente;
	private JTable tblPedidoCliente;
	private DefaultTableModel modeloPedidoCliente;
	private JPanel pnlListaClientes;
	private JTable tblListaClientes;
	private DefaultTableModel modeloListaClientes;

	// Pestaña Producto
	private JPanel pnlProducto;
	private JLabel lblCodProducto;
	private JTextField txtCodProducto;
	private JButton btnBuscarProducto;
	private JTextArea areaProducto;
	private JLabel lblAlertaProd;
	private JPanel pnlListaProductos;
	private JTable tblListaProductos;
	private DefaultTableModel modeloListaProductos;

	// Pestaña Pedido
	private JPanel pnlPedido;
	private JLabel lblNumPedido;
	private JTextField txtNumPedido;
	private JButton btnBuscarPedido;
	private JTextArea areaPedido;
	private JLabel lblItemsPedido;
	private JTable tblItemsPedido;
	private DefaultTableModel modeloItemsPedido;
	private JPanel pnlListaPedidos;
	private JTable tblListaPedidos;
	private DefaultTableModel modeloListaPedidos;

	// Pestaña Cancelación
	private JPanel pnlCancelacion;
	private JLabel lblNumCancelacion;
	private JTextField txtNumCancelacion;
	private JButton btnBuscarCancelacion;
	private JTextArea areaCancelacion;
	private JPanel pnlListaCancelaciones;
	private JTable tblListaCancelaciones;
	private DefaultTableModel modeloListaCancelaciones;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ConsultaGeneral dialog = new ConsultaGeneral();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ConsultaGeneral() {
		setResizable(false);
		setTitle("Consultas");
		setBounds(100, 100, 760, 600);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		tabbedPane = new JTabbedPane();
		tabbedPane.setBounds(10, 10, 735, 550);
		tabbedPane.setBackground(new Color(254, 252, 245));
		getContentPane().add(tabbedPane);

		// Pestaña "Por Cliente"
		pnlCliente = new JPanel();
		pnlCliente.setLayout(null);
		pnlCliente.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Por Cliente", pnlCliente);

		lblCodCliente = new JLabel("Código Cliente");
		lblCodCliente.setBounds(15, 15, 100, 20);
		pnlCliente.add(lblCodCliente);
		txtCodCliente = new JTextField();
		txtCodCliente.setBounds(120, 15, 120, 20);
		pnlCliente.add(txtCodCliente);
		btnBuscarCliente = new JButton("Buscar");
		btnBuscarCliente.setBackground(new Color(0, 121, 107));
		btnBuscarCliente.setForeground(Color.WHITE);
		btnBuscarCliente.setOpaque(true);
		btnBuscarCliente.setBorderPainted(false);
		btnBuscarCliente.addActionListener(this);
		btnBuscarCliente.setBounds(250, 15, 90, 20);
		pnlCliente.add(btnBuscarCliente);

		areaCliente = new JTextArea();
		areaCliente.setEditable(false);
		JScrollPane scpCli = new JScrollPane(areaCliente);
		scpCli.setBounds(15, 45, 700, 90);
		pnlCliente.add(scpCli);

		lblPedidoCliente = new JLabel("Pedido pendiente del cliente:");
		lblPedidoCliente.setBounds(15, 140, 220, 20);
		pnlCliente.add(lblPedidoCliente);
		modeloPedidoCliente = new DefaultTableModel();
		modeloPedidoCliente.addColumn("Nº Pedido");
		modeloPedidoCliente.addColumn("Total");
		modeloPedidoCliente.addColumn("Fecha");
		modeloPedidoCliente.addColumn("Hora");
		modeloPedidoCliente.addColumn("Estado");
		tblPedidoCliente = new JTable(modeloPedidoCliente);
		JScrollPane scpPedCli = new JScrollPane(tblPedidoCliente);
		scpPedCli.setBounds(15, 160, 700, 100);
		pnlCliente.add(scpPedCli);

		pnlListaClientes = new JPanel();
		pnlListaClientes.setBorder(new TitledBorder("Todos los clientes (doble clic para consultar)"));
		pnlListaClientes.setBounds(15, 270, 700, 235);
		pnlListaClientes.setLayout(null);
		pnlListaClientes.setBackground(new Color(254, 252, 245));
		pnlCliente.add(pnlListaClientes);
		modeloListaClientes = new DefaultTableModel();
		modeloListaClientes.addColumn("Código");
		modeloListaClientes.addColumn("Nombres");
		modeloListaClientes.addColumn("Apellidos");
		modeloListaClientes.addColumn("DNI");
		modeloListaClientes.addColumn("Celular");
		tblListaClientes = new JTable(modeloListaClientes);
		tblListaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblListaClientes.addMouseListener(this);
		JScrollPane scpListaCli = new JScrollPane(tblListaClientes);
		scpListaCli.setBounds(10, 25, 680, 200);
		pnlListaClientes.add(scpListaCli);

		// Pestaña "Por Producto"
		pnlProducto = new JPanel();
		pnlProducto.setLayout(null);
		pnlProducto.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Por Producto", pnlProducto);

		lblCodProducto = new JLabel("Código Producto");
		lblCodProducto.setBounds(15, 15, 110, 20);
		pnlProducto.add(lblCodProducto);
		txtCodProducto = new JTextField();
		txtCodProducto.setBounds(130, 15, 120, 20);
		pnlProducto.add(txtCodProducto);
		btnBuscarProducto = new JButton("Buscar");
		btnBuscarProducto.setBackground(new Color(0, 121, 107));
		btnBuscarProducto.setForeground(Color.WHITE);
		btnBuscarProducto.setOpaque(true);
		btnBuscarProducto.setBorderPainted(false);
		btnBuscarProducto.addActionListener(this);
		btnBuscarProducto.setBounds(260, 15, 90, 20);
		pnlProducto.add(btnBuscarProducto);

		areaProducto = new JTextArea();
		areaProducto.setEditable(false);
		JScrollPane scpProd = new JScrollPane(areaProducto);
		scpProd.setBounds(15, 45, 700, 150);
		pnlProducto.add(scpProd);

		lblAlertaProd = new JLabel("");
		lblAlertaProd.setForeground(Color.RED);
		lblAlertaProd.setBounds(15, 200, 400, 20);
		pnlProducto.add(lblAlertaProd);

		pnlListaProductos = new JPanel();
		pnlListaProductos.setBorder(new TitledBorder("Todos los productos (doble clic para consultar)"));
		pnlListaProductos.setBounds(15, 230, 700, 275);
		pnlListaProductos.setLayout(null);
		pnlListaProductos.setBackground(new Color(254, 252, 245));
		pnlProducto.add(pnlListaProductos);
		modeloListaProductos = new DefaultTableModel();
		modeloListaProductos.addColumn("Código");
		modeloListaProductos.addColumn("Nombre");
		modeloListaProductos.addColumn("Categoría");
		modeloListaProductos.addColumn("Precio");
		modeloListaProductos.addColumn("Stock");
		modeloListaProductos.addColumn("Stock Mín.");
		tblListaProductos = new JTable(modeloListaProductos);
		tblListaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblListaProductos.addMouseListener(this);
		JScrollPane scpListaProd = new JScrollPane(tblListaProductos);
		scpListaProd.setBounds(10, 25, 680, 240);
		pnlListaProductos.add(scpListaProd);

		// Pestaña "Por Pedido"
		pnlPedido = new JPanel();
		pnlPedido.setLayout(null);
		pnlPedido.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Por Pedido", pnlPedido);

		lblNumPedido = new JLabel("Nº Pedido");
		lblNumPedido.setBounds(15, 15, 80, 20);
		pnlPedido.add(lblNumPedido);
		txtNumPedido = new JTextField();
		txtNumPedido.setBounds(100, 15, 120, 20);
		pnlPedido.add(txtNumPedido);
		btnBuscarPedido = new JButton("Buscar");
		btnBuscarPedido.setBackground(new Color(0, 121, 107));
		btnBuscarPedido.setForeground(Color.WHITE);
		btnBuscarPedido.setOpaque(true);
		btnBuscarPedido.setBorderPainted(false);
		btnBuscarPedido.addActionListener(this);
		btnBuscarPedido.setBounds(230, 15, 90, 20);
		pnlPedido.add(btnBuscarPedido);

		areaPedido = new JTextArea();
		areaPedido.setEditable(false);
		JScrollPane scpPed = new JScrollPane(areaPedido);
		scpPed.setBounds(15, 45, 700, 90);
		pnlPedido.add(scpPed);

		lblItemsPedido = new JLabel("Items del pedido:");
		lblItemsPedido.setBounds(15, 140, 200, 20);
		pnlPedido.add(lblItemsPedido);
		modeloItemsPedido = new DefaultTableModel();
		modeloItemsPedido.addColumn("Producto");
		modeloItemsPedido.addColumn("Cantidad");
		modeloItemsPedido.addColumn("Subtotal");
		tblItemsPedido = new JTable(modeloItemsPedido);
		JScrollPane scpItemsPed = new JScrollPane(tblItemsPedido);
		scpItemsPed.setBounds(15, 160, 700, 100);
		pnlPedido.add(scpItemsPed);

		pnlListaPedidos = new JPanel();
		pnlListaPedidos.setBorder(new TitledBorder("Todos los pedidos (doble clic para consultar)"));
		pnlListaPedidos.setBounds(15, 270, 700, 235);
		pnlListaPedidos.setLayout(null);
		pnlListaPedidos.setBackground(new Color(254, 252, 245));
		pnlPedido.add(pnlListaPedidos);
		modeloListaPedidos = new DefaultTableModel();
		modeloListaPedidos.addColumn("Nº Pedido");
		modeloListaPedidos.addColumn("Cód. Cliente");
		modeloListaPedidos.addColumn("Total");
		modeloListaPedidos.addColumn("Fecha");
		modeloListaPedidos.addColumn("Hora");
		modeloListaPedidos.addColumn("Estado");
		tblListaPedidos = new JTable(modeloListaPedidos);
		tblListaPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblListaPedidos.addMouseListener(this);
		JScrollPane scpListaPed = new JScrollPane(tblListaPedidos);
		scpListaPed.setBounds(10, 25, 680, 200);
		pnlListaPedidos.add(scpListaPed);

		// Pestaña "Por Cancelación"
		pnlCancelacion = new JPanel();
		pnlCancelacion.setLayout(null);
		pnlCancelacion.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Por Cancelación", pnlCancelacion);

		lblNumCancelacion = new JLabel("Nº Cancelación");
		lblNumCancelacion.setBounds(15, 15, 110, 20);
		pnlCancelacion.add(lblNumCancelacion);
		txtNumCancelacion = new JTextField();
		txtNumCancelacion.setBounds(130, 15, 120, 20);
		pnlCancelacion.add(txtNumCancelacion);
		btnBuscarCancelacion = new JButton("Buscar");
		btnBuscarCancelacion.setBackground(new Color(0, 121, 107));
		btnBuscarCancelacion.setForeground(Color.WHITE);
		btnBuscarCancelacion.setOpaque(true);
		btnBuscarCancelacion.setBorderPainted(false);
		btnBuscarCancelacion.addActionListener(this);
		btnBuscarCancelacion.setBounds(260, 15, 90, 20);
		pnlCancelacion.add(btnBuscarCancelacion);

		areaCancelacion = new JTextArea();
		areaCancelacion.setEditable(false);
		JScrollPane scpCanc = new JScrollPane(areaCancelacion);
		scpCanc.setBounds(15, 45, 700, 215);
		pnlCancelacion.add(scpCanc);

		pnlListaCancelaciones = new JPanel();
		pnlListaCancelaciones.setBorder(new TitledBorder("Todas las cancelaciones (doble clic para consultar)"));
		pnlListaCancelaciones.setBounds(15, 270, 700, 235);
		pnlListaCancelaciones.setLayout(null);
		pnlListaCancelaciones.setBackground(new Color(254, 252, 245));
		pnlCancelacion.add(pnlListaCancelaciones);
		modeloListaCancelaciones = new DefaultTableModel();
		modeloListaCancelaciones.addColumn("Nº Cancelación");
		modeloListaCancelaciones.addColumn("Nº Pedido");
		modeloListaCancelaciones.addColumn("Motivo");
		modeloListaCancelaciones.addColumn("Fecha");
		modeloListaCancelaciones.addColumn("Hora");
		tblListaCancelaciones = new JTable(modeloListaCancelaciones);
		tblListaCancelaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblListaCancelaciones.addMouseListener(this);
		JScrollPane scpListaCanc = new JScrollPane(tblListaCancelaciones);
		scpListaCanc.setBounds(10, 25, 680, 200);
		pnlListaCancelaciones.add(scpListaCanc);

		listarClientes();
		listarProductos();
		listarPedidos();
		listarCancelaciones();
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnBuscarCliente) {
			actionPerformedBtnBuscarCliente(arg0);
		}
		if (arg0.getSource() == btnBuscarProducto) {
			actionPerformedBtnBuscarProducto(arg0);
		}
		if (arg0.getSource() == btnBuscarPedido) {
			actionPerformedBtnBuscarPedido(arg0);
		}
		if (arg0.getSource() == btnBuscarCancelacion) {
			actionPerformedBtnBuscarCancelacion(arg0);
		}
	}

	protected void actionPerformedBtnBuscarCliente(ActionEvent arg0) {
		consultarCliente();
	}

	protected void actionPerformedBtnBuscarProducto(ActionEvent arg0) {
		consultarProducto();
	}

	protected void actionPerformedBtnBuscarPedido(ActionEvent arg0) {
		consultarPedido();
	}

	protected void actionPerformedBtnBuscarCancelacion(ActionEvent arg0) {
		consultarCancelacion();
	}

	// Eventos del mouse (doble clic en las tablas de lista)
	public void mouseClicked(MouseEvent arg0) {
		if (arg0.getClickCount() != 2) {
			return;
		}
		if (arg0.getSource() == tblListaClientes) {
			mouseClickedTblListaClientes(arg0);
		}
		if (arg0.getSource() == tblListaProductos) {
			mouseClickedTblListaProductos(arg0);
		}
		if (arg0.getSource() == tblListaPedidos) {
			mouseClickedTblListaPedidos(arg0);
		}
		if (arg0.getSource() == tblListaCancelaciones) {
			mouseClickedTblListaCancelaciones(arg0);
		}
	}

	protected void mouseClickedTblListaClientes(MouseEvent arg0) {
		int fila = tblListaClientes.getSelectedRow();
		if (fila != -1) {
			txtCodCliente.setText(modeloListaClientes.getValueAt(fila, 0).toString());
			consultarCliente();
		}
	}

	protected void mouseClickedTblListaProductos(MouseEvent arg0) {
		int fila = tblListaProductos.getSelectedRow();
		if (fila != -1) {
			txtCodProducto.setText(modeloListaProductos.getValueAt(fila, 0).toString());
			consultarProducto();
		}
	}

	protected void mouseClickedTblListaPedidos(MouseEvent arg0) {
		int fila = tblListaPedidos.getSelectedRow();
		if (fila != -1) {
			txtNumPedido.setText(modeloListaPedidos.getValueAt(fila, 0).toString());
			consultarPedido();
		}
	}

	protected void mouseClickedTblListaCancelaciones(MouseEvent arg0) {
		int fila = tblListaCancelaciones.getSelectedRow();
		if (fila != -1) {
			txtNumCancelacion.setText(modeloListaCancelaciones.getValueAt(fila, 0).toString());
			consultarCancelacion();
		}
	}

	public void mouseEntered(MouseEvent arg0) {
	}

	public void mouseExited(MouseEvent arg0) {
	}

	public void mousePressed(MouseEvent arg0) {
	}

	public void mouseReleased(MouseEvent arg0) {
	}

	// Métodos tipo void (sin parámetros)
	private void listarClientes() {
		modeloListaClientes.setRowCount(0);
		Cliente c;
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			c = MenuPrincipal.clientes.obtener(i);
			Object[] fila = { c.getCodCliente(), c.getNombres(), c.getApellidos(), c.getDni(), c.getCelular() };
			modeloListaClientes.addRow(fila);
		}
	}

	private void listarProductos() {
		modeloListaProductos.setRowCount(0);
		Producto p;
		for (int i = 0; i < MenuPrincipal.productos.tamaño(); i++) {
			p = MenuPrincipal.productos.obtener(i);
			Object[] fila = { p.getCodProducto(), p.getNombre(), p.getCategoria(),
					p.getPrecio(), p.getStock(), p.getStockMinimo() };
			modeloListaProductos.addRow(fila);
		}
	}

	private void listarPedidos() {
		modeloListaPedidos.setRowCount(0);
		Pedido p;
		for (int i = 0; i < MenuPrincipal.pedidos.tamaño(); i++) {
			p = MenuPrincipal.pedidos.obtener(i);
			Object[] fila = { p.getNumPedido(), p.getCodCliente(), p.getTotal(),
					p.getFecha(), p.getHora(), nombreEstado(p.getEstado()) };
			modeloListaPedidos.addRow(fila);
		}
	}

	private void listarCancelaciones() {
		modeloListaCancelaciones.setRowCount(0);
		Cancelacion c;
		for (int i = 0; i < MenuPrincipal.cancelaciones.tamaño(); i++) {
			c = MenuPrincipal.cancelaciones.obtener(i);
			Object[] fila = { c.getNumCancelacion(), c.getNumPedido(), c.getMotivo(), c.getFecha(), c.getHora() };
			modeloListaCancelaciones.addRow(fila);
		}
	}

	private void consultarCliente() {
		int cod;
		try {
			cod = leerCodCliente();
		} catch (NumberFormatException e) {
			mensaje("El código debe ser numérico.");
			return;
		}
		Cliente cli = MenuPrincipal.clientes.buscar(cod);
		modeloPedidoCliente.setRowCount(0);
		if (cli == null) {
			areaCliente.setText("");
			mensaje("El cliente no existe.");
			return;
		}
		areaCliente.setText("Código: " + cli.getCodCliente()
				+ "\nNombres: " + cli.getNombres()
				+ "\nApellidos: " + cli.getApellidos()
				+ "\nDNI: " + cli.getDni()
				+ "\nCelular: " + cli.getCelular());

		boolean tiene = false;
		Pedido p;
		for (int i = 0; i < MenuPrincipal.pedidos.tamaño(); i++) {
			p = MenuPrincipal.pedidos.obtener(i);
			if (p.getCodCliente() == cod && p.getEstado() == 0) {
				Object[] fila = { p.getNumPedido(), p.getTotal(), p.getFecha(), p.getHora(), "Pendiente" };
				modeloPedidoCliente.addRow(fila);
				tiene = true;
			}
		}
		if (!tiene) {
			mensaje("El cliente no tiene pedido pendiente.");
		}
	}

	private void consultarProducto() {
		int cod;
		try {
			cod = leerCodProducto();
		} catch (NumberFormatException e) {
			mensaje("El código debe ser numérico.");
			return;
		}
		Producto prod = MenuPrincipal.productos.buscar(cod);
		lblAlertaProd.setText("");
		if (prod == null) {
			areaProducto.setText("");
			mensaje("El producto no existe.");
			return;
		}
		areaProducto.setText("Código: " + prod.getCodProducto()
				+ "\nNombre: " + prod.getNombre()
				+ "\nCategoría: " + prod.getCategoria()
				+ "\nPrecio: S/ " + prod.getPrecio()
				+ "\nStock: " + prod.getStock()
				+ "\nStock mínimo: " + prod.getStockMinimo());

		if (prod.getStock() == 0) {
			lblAlertaProd.setText("¡Sin stock disponible!");
		} else if (prod.getStock() <= prod.getStockMinimo()) {
			lblAlertaProd.setText("¡Stock bajo el mínimo!");
		}
	}

	private void consultarPedido() {
		int num;
		try {
			num = leerNumPedido();
		} catch (NumberFormatException e) {
			mensaje("El número debe ser numérico.");
			return;
		}
		Pedido ped = MenuPrincipal.pedidos.buscar(num);
		modeloItemsPedido.setRowCount(0);
		if (ped == null) {
			areaPedido.setText("");
			mensaje("El pedido no existe.");
			return;
		}
		areaPedido.setText("Pedido Nº: " + ped.getNumPedido()
				+ "\nCliente: " + ped.getCodCliente() + " - " + nombreCliente(ped.getCodCliente())
				+ "\nFecha: " + ped.getFecha() + " " + ped.getHora()
				+ "\nTotal: S/ " + String.format("%.2f", ped.getTotal())
				+ "\nEstado: " + nombreEstado(ped.getEstado()));

		ItemPedido it;
		Producto prod;
		String nombreProd;
		for (int i = 0; i < ped.getItems().size(); i++) {
			it = ped.getItems().get(i);
			prod = MenuPrincipal.productos.buscar(it.getCodProducto());
			if (prod != null) {
				nombreProd = prod.getNombre();
			} else {
				nombreProd = "?";
			}
			Object[] fila = { nombreProd, it.getCantidad(), it.getSubtotal() };
			modeloItemsPedido.addRow(fila);
		}
	}

	private void consultarCancelacion() {
		int num;
		try {
			num = leerNumCancelacion();
		} catch (NumberFormatException e) {
			mensaje("El número debe ser numérico.");
			return;
		}
		Cancelacion canc = MenuPrincipal.cancelaciones.buscar(num);
		if (canc == null) {
			areaCancelacion.setText("");
			mensaje("La cancelación no existe.");
			return;
		}
		String texto = "Nº Cancelación: " + canc.getNumCancelacion()
				+ "\nMotivo: " + canc.getMotivo()
				+ "\nFecha: " + canc.getFecha()
				+ "\nHora: " + canc.getHora()
				+ "\n\n--- Pedido cancelado ---\n";

		Pedido ped = MenuPrincipal.pedidos.buscar(canc.getNumPedido());
		if (ped != null) {
			texto = texto + "Nº Pedido: " + ped.getNumPedido()
					+ "\nCliente: " + ped.getCodCliente() + " - " + nombreCliente(ped.getCodCliente())
					+ "\nTotal: S/ " + String.format("%.2f", ped.getTotal())
					+ "\nFecha pedido: " + ped.getFecha();
		} else {
			texto = texto + "Nº Pedido: " + canc.getNumPedido() + " (no encontrado)";
		}
		areaCancelacion.setText(texto);
	}

	// Métodos que retornan valor
	private String nombreEstado(int estado) {
		if (estado == 0) {
			return "Pendiente";
		}
		if (estado == 1) {
			return "Entregado";
		}
		return "Cancelado";
	}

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

	private int leerCodCliente() {
		return Integer.parseInt(txtCodCliente.getText().trim());
	}

	private int leerCodProducto() {
		return Integer.parseInt(txtCodProducto.getText().trim());
	}

	private int leerNumPedido() {
		return Integer.parseInt(txtNumPedido.getText().trim());
	}

	private int leerNumCancelacion() {
		return Integer.parseInt(txtNumCancelacion.getText().trim());
	}

	private void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}
}
