package gui;

import clases.Cliente;
import clases.Producto;
import clases.Pedido;
import clases.ItemPedido;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RegistroPedidos extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JTabbedPane tabbedPane;
	private JPanel pnlRegistrar;
	private JPanel pnlConsultar;
	private JPanel pnlCabecera;
	private JPanel pnlItem;

	private JLabel lblNumPedido;
	private JLabel lblFecha;
	private JLabel lblHora;
	private JLabel lblCliente;
	private JLabel lblProducto;
	private JLabel lblCantidad;
	private JLabel lblTotal;

	private JTextField txtNumPedido;
	private JTextField txtFecha;
	private JTextField txtHora;
	private JComboBox<String> cmbCliente;
	private JComboBox<String> cmbProducto;
	private JTextField txtCantidad;
	private JTextField txtTotal;

	private JButton btnAgregar;
	private JButton btnQuitar;
	private JButton btnRegistrar;
	private JButton btnLimpiar;
	private JButton btnEntregado;

	private JScrollPane scrollItems;
	private JScrollPane scrollPedidos;
	private JTable tblItems;
	private JTable tblPedidos;
	private DefaultTableModel modeloItems;
	private DefaultTableModel modeloPedidos;

	private ArrayList<ItemPedido> itemsActuales = new ArrayList<ItemPedido>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			RegistroPedidos dialog = new RegistroPedidos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public RegistroPedidos() {
		setResizable(false);
		setTitle("Registro | Pedido");
		setBounds(100, 100, 740, 560);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		tabbedPane = new JTabbedPane();
		tabbedPane.setBounds(10, 10, 715, 510);
		tabbedPane.setBackground(new Color(254, 252, 245));
		getContentPane().add(tabbedPane);

		// Pestaña "Registrar Pedido"
		pnlRegistrar = new JPanel();
		pnlRegistrar.setLayout(null);
		pnlRegistrar.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Registrar Pedido", pnlRegistrar);

		pnlCabecera = new JPanel();
		pnlCabecera.setBorder(new TitledBorder("Datos del Pedido"));
		pnlCabecera.setBounds(10, 10, 690, 70);
		pnlCabecera.setLayout(null);
		pnlCabecera.setBackground(new Color(254, 252, 245));
		pnlRegistrar.add(pnlCabecera);

		lblNumPedido = new JLabel("Nº Pedido");
		lblNumPedido.setBounds(15, 25, 70, 20);
		pnlCabecera.add(lblNumPedido);
		txtNumPedido = new JTextField();
		txtNumPedido.setEditable(false);
		txtNumPedido.setBounds(90, 25, 90, 20);
		pnlCabecera.add(txtNumPedido);

		lblFecha = new JLabel("Fecha");
		lblFecha.setBounds(200, 25, 50, 20);
		pnlCabecera.add(lblFecha);
		txtFecha = new JTextField();
		txtFecha.setEditable(false);
		txtFecha.setBounds(245, 25, 90, 20);
		pnlCabecera.add(txtFecha);

		lblHora = new JLabel("Hora");
		lblHora.setBounds(350, 25, 40, 20);
		pnlCabecera.add(lblHora);
		txtHora = new JTextField();
		txtHora.setEditable(false);
		txtHora.setBounds(390, 25, 90, 20);
		pnlCabecera.add(txtHora);

		lblCliente = new JLabel("Cliente");
		lblCliente.setBounds(495, 25, 50, 20);
		pnlCabecera.add(lblCliente);
		cmbCliente = new JComboBox<String>();
		cmbCliente.addActionListener(this);
		cmbCliente.setBounds(540, 25, 140, 20);
		pnlCabecera.add(cmbCliente);

		pnlItem = new JPanel();
		pnlItem.setBorder(new TitledBorder("Agregar Producto"));
		pnlItem.setBounds(10, 90, 690, 70);
		pnlItem.setLayout(null);
		pnlItem.setBackground(new Color(254, 252, 245));
		pnlRegistrar.add(pnlItem);

		lblProducto = new JLabel("Producto");
		lblProducto.setBounds(15, 25, 60, 20);
		pnlItem.add(lblProducto);
		cmbProducto = new JComboBox<String>();
		cmbProducto.addActionListener(this);
		cmbProducto.setBounds(80, 25, 260, 20);
		pnlItem.add(cmbProducto);

		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(360, 25, 60, 20);
		pnlItem.add(lblCantidad);
		txtCantidad = new JTextField();
		txtCantidad.setBounds(420, 25, 60, 20);
		pnlItem.add(txtCantidad);

		btnAgregar = new JButton("Agregar");
		btnAgregar.setBackground(new Color(46, 125, 50));
		btnAgregar.setForeground(Color.WHITE);
		btnAgregar.setOpaque(true);
		btnAgregar.setBorderPainted(false);
		btnAgregar.addActionListener(this);
		btnAgregar.setBounds(490, 25, 90, 20);
		pnlItem.add(btnAgregar);

		btnQuitar = new JButton("Quitar");
		btnQuitar.setBackground(new Color(198, 40, 40));
		btnQuitar.setForeground(Color.WHITE);
		btnQuitar.setOpaque(true);
		btnQuitar.setBorderPainted(false);
		btnQuitar.addActionListener(this);
		btnQuitar.setBounds(585, 25, 90, 20);
		pnlItem.add(btnQuitar);

		scrollItems = new JScrollPane();
		scrollItems.setBounds(10, 170, 690, 220);
		pnlRegistrar.add(scrollItems);

		tblItems = new JTable();
		tblItems.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblItems.setFillsViewportHeight(true);
		scrollItems.setViewportView(tblItems);

		modeloItems = new DefaultTableModel();
		modeloItems.addColumn("CÓD. PRODUCTO");
		modeloItems.addColumn("NOMBRE");
		modeloItems.addColumn("CANTIDAD");
		modeloItems.addColumn("SUBTOTAL");
		tblItems.setModel(modeloItems);

		lblTotal = new JLabel("Total S/");
		lblTotal.setBounds(480, 400, 60, 20);
		pnlRegistrar.add(lblTotal);
		txtTotal = new JTextField("0.00");
		txtTotal.setEditable(false);
		txtTotal.setBounds(540, 400, 160, 20);
		pnlRegistrar.add(txtTotal);

		btnRegistrar = new JButton("Registrar Pedido");
		btnRegistrar.setBackground(new Color(46, 125, 50));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setOpaque(true);
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(10, 435, 150, 25);
		pnlRegistrar.add(btnRegistrar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBackground(new Color(100, 110, 120));
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setOpaque(true);
		btnLimpiar.setBorderPainted(false);
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(170, 435, 110, 25);
		pnlRegistrar.add(btnLimpiar);

		// Pestaña "Consultar / Entregar"
		pnlConsultar = new JPanel();
		pnlConsultar.setLayout(null);
		pnlConsultar.setBackground(new Color(254, 252, 245));
		tabbedPane.addTab("Consultar / Entregar", pnlConsultar);

		scrollPedidos = new JScrollPane();
		scrollPedidos.setBounds(10, 10, 690, 400);
		pnlConsultar.add(scrollPedidos);

		tblPedidos = new JTable();
		tblPedidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblPedidos.setFillsViewportHeight(true);
		scrollPedidos.setViewportView(tblPedidos);

		modeloPedidos = new DefaultTableModel();
		modeloPedidos.addColumn("Nº PEDIDO");
		modeloPedidos.addColumn("CÓD. CLIENTE");
		modeloPedidos.addColumn("TOTAL");
		modeloPedidos.addColumn("FECHA");
		modeloPedidos.addColumn("HORA");
		modeloPedidos.addColumn("ESTADO");
		tblPedidos.setModel(modeloPedidos);

		btnEntregado = new JButton("Marcar Entregado");
		btnEntregado.setBackground(new Color(0, 121, 107));
		btnEntregado.setForeground(Color.WHITE);
		btnEntregado.setOpaque(true);
		btnEntregado.setBorderPainted(false);
		btnEntregado.addActionListener(this);
		btnEntregado.setBounds(10, 420, 160, 25);
		pnlConsultar.add(btnEntregado);

		limpiarCampos();
		cargarCombos();
		listarPedidos();
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnAgregar) {
			actionPerformedBtnAgregar(arg0);
		}
		if (arg0.getSource() == btnQuitar) {
			actionPerformedBtnQuitar(arg0);
		}
		if (arg0.getSource() == btnRegistrar) {
			actionPerformedBtnRegistrar(arg0);
		}
		if (arg0.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(arg0);
		}
		if (arg0.getSource() == btnEntregado) {
			actionPerformedBtnEntregado(arg0);
		}
		if (arg0.getSource() == cmbCliente) {
			actionPerformedCmbCliente(arg0);
		}
		if (arg0.getSource() == cmbProducto) {
			actionPerformedCmbProducto(arg0);
		}
	}

	protected void actionPerformedCmbCliente(ActionEvent arg0) {
	}

	protected void actionPerformedCmbProducto(ActionEvent arg0) {
	}

	protected void actionPerformedBtnAgregar(ActionEvent arg0) {
		if (leerProductoSeleccionado() == null) {
			mensaje("No hay productos disponibles.");
			return;
		}
		int cantidad;
		try {
			cantidad = leerCantidad();
		} catch (NumberFormatException e) {
			error("La CANTIDAD debe ser un número válido", txtCantidad);
			return;
		}
		if (cantidad <= 0) {
			error("La CANTIDAD debe ser mayor que cero", txtCantidad);
			return;
		}

		int cod = extraerCodigo(leerProductoSeleccionado());
		Producto prod = MenuPrincipal.productos.buscar(cod);
		if (prod == null) {
			return;
		}

		// Busca si el producto ya fue agregado al pedido
		ItemPedido existente = null;
		int yaAgregado = 0;
		for (int i = 0; i < itemsActuales.size(); i++) {
			ItemPedido it = itemsActuales.get(i);
			if (it.getCodProducto() == cod) {
				existente = it;
				yaAgregado = it.getCantidad();
			}
		}
		if (cantidad + yaAgregado > prod.getStock()) {
			mensaje("Stock insuficiente. Disponible: " + (prod.getStock() - yaAgregado));
			return;
		}

		if (existente != null) {
			// Acumula cantidad y subtotal en el item ya presente (una fila por producto)
			existente.setCantidad(existente.getCantidad() + cantidad);
			existente.setSubtotal(existente.getSubtotal() + prod.getPrecio() * cantidad);
		} else {
			double subtotal = prod.getPrecio() * cantidad;
			itemsActuales.add(new ItemPedido(cod, cantidad, subtotal));
		}
		listarItems();
		txtCantidad.setText("");
	}

	protected void actionPerformedBtnQuitar(ActionEvent arg0) {
		int fila = tblItems.getSelectedRow();
		if (fila == -1) {
			mensaje("Seleccione un item de la tabla.");
			return;
		}
		itemsActuales.remove(fila);
		listarItems();
	}

	protected void actionPerformedBtnRegistrar(ActionEvent arg0) {
		if (itemsActuales.isEmpty()) {
			mensaje("Agregue al menos un item al pedido.");
			return;
		}
		if (leerClienteSeleccionado() == null) {
			mensaje("Seleccione un cliente.");
			return;
		}

		int codCliente = extraerCodigo(leerClienteSeleccionado());

		double total = 0;
		for (int i = 0; i < itemsActuales.size(); i++) {
			ItemPedido it = itemsActuales.get(i);
			total += it.getSubtotal();
		}

		// Descuenta el stock de cada producto pedido
		for (int i = 0; i < itemsActuales.size(); i++) {
			ItemPedido it = itemsActuales.get(i);
			Producto prod = MenuPrincipal.productos.buscar(it.getCodProducto());
			if (prod != null) {
				prod.setStock(prod.getStock() - it.getCantidad());
			}
		}

		int num = MenuPrincipal.pedidos.numeroCorrelativo();
		String fecha = txtFecha.getText();
		String hora = txtHora.getText();

		ArrayList<ItemPedido> copiaItems = new ArrayList<ItemPedido>(itemsActuales);
		Pedido nuevo = new Pedido(num, codCliente, copiaItems, total, fecha, hora, 0);
		MenuPrincipal.pedidos.adicionar(nuevo);
		MenuPrincipal.pedidos.grabarPedidos();
		MenuPrincipal.productos.grabarProductos();

		mensaje("Pedido registrado. Nº " + num + " — Total S/ " + String.format("%.2f", total));

		limpiarCampos();
		cargarCombos();
		listarPedidos();
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		limpiarCampos();
	}

	protected void actionPerformedBtnEntregado(ActionEvent arg0) {
		int fila = tblPedidos.getSelectedRow();
		if (fila == -1) {
			mensaje("Seleccione un pedido de la tabla.");
			return;
		}
		Pedido ped = MenuPrincipal.pedidos.obtener(fila);
		if (ped.getEstado() != 0) {
			mensaje("Solo se puede entregar un pedido pendiente.");
			return;
		}

		ped.setEstado(1);
		MenuPrincipal.pedidos.grabarPedidos();
		listarPedidos();
		cargarCombos();
		mensaje("Pedido marcado como entregado.");
	}

	// Métodos tipo void (sin parámetros)
	private void limpiarCampos() {
		txtNumPedido.setText("" + MenuPrincipal.pedidos.numeroCorrelativo());
		txtFecha.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		txtHora.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
		itemsActuales.clear();
		modeloItems.setRowCount(0);
		txtTotal.setText("0.00");
		txtCantidad.setText("");
	}

	private void cargarCombos() {
		cargarComboClientes();
		cargarComboProductos();
	}

	private void cargarComboClientes() {
		cmbCliente.removeAllItems();
		// Agregamos el cliente general al combo box de clientes
		cmbCliente.addItem("300000 - Cliente General");
		Cliente cliente;

		// Recorremos los clientes menos el cliente general para agregar al combo box
		// solo los clientes que no tienen pedidos pendientes
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			cliente = MenuPrincipal.clientes.obtener(i);

			// Si encuentra al cliente general, pasa al siguiente cliente sin agregarlo
			if (cliente.getCodCliente() == 300000) {
				continue;
			}
			if (!MenuPrincipal.pedidos.clienteTienePedidoPendiente(cliente.getCodCliente())) {
				cmbCliente.addItem(cliente.getCodCliente() + " - " + cliente.getNombres() + " " + cliente.getApellidos());
			}
		}
	}

	private void cargarComboProductos() {
		cmbProducto.removeAllItems();
		// Solo se agregan al combo box los productos con stock disponible
		Producto p;
		for (int i = 0; i < MenuPrincipal.productos.tamaño(); i++) {
			p = MenuPrincipal.productos.obtener(i);
			if (p.getStock() > 0) {
				cmbProducto.addItem(p.getCodProducto() + " - " + p.getNombre() + " (S/ " + p.getPrecio() + ")");
			}
		}
	}

	private void listarItems() {
		modeloItems.setRowCount(0);
		double total = 0;
		ItemPedido it;
		Producto prod;
		for (int i = 0; i < itemsActuales.size(); i++) {
			it = itemsActuales.get(i);
			prod = MenuPrincipal.productos.buscar(it.getCodProducto());
			Object[] fila = { 
				it.getCodProducto(),
				prod.getNombre(),
				it.getCantidad(),
				it.getSubtotal()
			};
			modeloItems.addRow(fila);
			total = total + it.getSubtotal();
		}
		txtTotal.setText(String.format("%.2f", total));
	}

	private void listarPedidos() {
		modeloPedidos.setRowCount(0);
		Pedido p;
		for (int i = 0; i < MenuPrincipal.pedidos.tamaño(); i++) {
			p = MenuPrincipal.pedidos.obtener(i);
			Object[] fila = { p.getNumPedido(),
					p.getCodCliente(),
					p.getTotal(),
					p.getFecha(),
					p.getHora(),
					nombreEstado(p.getEstado()) };
			modeloPedidos.addRow(fila);
		}
	}

	// Métodos tipo void (con parámetros)
	private void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}

	private void error(String s, JTextField txt) {
		mensaje(s);
		txt.setText("");
		txt.requestFocus();
	}

	// Métodos que retornan valor
	private int leerCantidad() {
		return Integer.parseInt(txtCantidad.getText().trim());
	}

	private String leerClienteSeleccionado() {
		return (String) cmbCliente.getSelectedItem();
	}

	private String leerProductoSeleccionado() {
		return (String) cmbProducto.getSelectedItem();
	}

	private int extraerCodigo(String itemCombo) {
		return Integer.parseInt(itemCombo.split(" - ")[0].trim());
	}

	private String nombreEstado(int estado) {
		if (estado == 0) {
			return "Pendiente";
		}
		if (estado == 1) {
			return "Entregado";
		}
		return "Cancelado";
	}
}
