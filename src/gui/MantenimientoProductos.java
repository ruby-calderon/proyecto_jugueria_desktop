package gui;

import clases.Producto;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.border.TitledBorder;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;

public class MantenimientoProductos extends JDialog implements ActionListener, KeyListener, MouseListener {

	private static final long serialVersionUID = 1L;

	private JPanel pnlDatos;
	private JLabel lblCodigo;
	private JLabel lblNombre;
	private JLabel lblCategoria;
	private JLabel lblPrecio;
	private JLabel lblStock;
	private JLabel lblStockMinimo;
	private JLabel lblAlerta;
	private JTextField txtCodigo;
	private JTextField txtNombre;
	private JComboBox<String> cmbCategoria;
	private JTextField txtPrecio;
	private JTextField txtStock;
	private JTextField txtStockMinimo;
	private JScrollPane scrollPane;
	private JButton btnAdicionar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnBuscar;
	private JTable tblProductos;
	private DefaultTableModel modelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MantenimientoProductos dialog = new MantenimientoProductos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MantenimientoProductos() {
		setResizable(false);
		setTitle("Mantenimiento | Producto");
		setBounds(100, 100, 810, 520);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		pnlDatos = new JPanel();
		pnlDatos.setBorder(new TitledBorder("Datos del Producto"));
		pnlDatos.setBounds(10, 10, 775, 155);
		pnlDatos.setLayout(null);
		pnlDatos.setBackground(new Color(254, 252, 245));
		getContentPane().add(pnlDatos);

		lblCodigo = new JLabel("Código");
		lblCodigo.setBounds(10, 25, 110, 23);
		pnlDatos.add(lblCodigo);

		lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(10, 50, 70, 23);
		pnlDatos.add(lblNombre);

		lblCategoria = new JLabel("Categoría");
		lblCategoria.setBounds(10, 75, 70, 23);
		pnlDatos.add(lblCategoria);

		lblPrecio = new JLabel("Precio S/");
		lblPrecio.setBounds(330, 25, 70, 23);
		pnlDatos.add(lblPrecio);

		lblStock = new JLabel("Stock");
		lblStock.setBounds(330, 50, 70, 23);
		pnlDatos.add(lblStock);

		lblStockMinimo = new JLabel("Stock mínimo");
		lblStockMinimo.setBounds(330, 75, 80, 23);
		pnlDatos.add(lblStockMinimo);

		txtCodigo = new JTextField();
		txtCodigo.setBounds(90, 25, 86, 23);
		pnlDatos.add(txtCodigo);
		txtCodigo.setEditable(false);
		txtCodigo.setColumns(10);

		txtNombre = new JTextField();
		txtNombre.setBounds(90, 50, 230, 23);
		pnlDatos.add(txtNombre);
		txtNombre.setEditable(false);
		txtNombre.setColumns(10);

		cmbCategoria = new JComboBox<String>();
		cmbCategoria.addItem("jugo");
		cmbCategoria.addItem("batido");
		cmbCategoria.addItem("sándwich");
		cmbCategoria.setBounds(90, 75, 230, 23);
		cmbCategoria.setEnabled(false);
		pnlDatos.add(cmbCategoria);

		txtPrecio = new JTextField();
		txtPrecio.setBounds(410, 25, 86, 23);
		pnlDatos.add(txtPrecio);
		txtPrecio.setEditable(false);
		txtPrecio.setColumns(10);

		txtStock = new JTextField();
		txtStock.setBounds(410, 50, 86, 23);
		pnlDatos.add(txtStock);
		txtStock.setEditable(false);
		txtStock.setColumns(10);

		txtStockMinimo = new JTextField();
		txtStockMinimo.setBounds(410, 75, 86, 23);
		pnlDatos.add(txtStockMinimo);
		txtStockMinimo.setEditable(false);
		txtStockMinimo.setColumns(10);

		lblAlerta = new JLabel("¡Stock bajo el mínimo!");
		lblAlerta.setForeground(Color.RED);
		lblAlerta.setBounds(330, 100, 200, 23);
		lblAlerta.setVisible(false);
		pnlDatos.add(lblAlerta);

		btnAdicionar = new JButton("Adicionar");
		btnAdicionar.setBackground(new Color(46, 125, 50));
		btnAdicionar.setForeground(Color.WHITE);
		btnAdicionar.setOpaque(true);
		btnAdicionar.setBorderPainted(false);
		btnAdicionar.addActionListener(this);
		btnAdicionar.setBounds(610, 25, 150, 23);
		pnlDatos.add(btnAdicionar);

		btnModificar = new JButton("Modificar");
		btnModificar.setBackground(new Color(230, 81, 0));
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setOpaque(true);
		btnModificar.setBorderPainted(false);
		btnModificar.addActionListener(this);
		btnModificar.setBounds(610, 50, 150, 23);
		pnlDatos.add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBackground(new Color(198, 40, 40));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setOpaque(true);
		btnEliminar.setBorderPainted(false);
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(610, 75, 150, 23);
		pnlDatos.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBackground(new Color(100, 110, 120));
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setOpaque(true);
		btnLimpiar.setBorderPainted(false);
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(610, 100, 150, 23);
		pnlDatos.add(btnLimpiar);

		btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(0, 121, 107));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setOpaque(true);
		btnBuscar.setBorderPainted(false);
		btnBuscar.addActionListener(this);
		btnBuscar.setBounds(610, 125, 150, 23);
		pnlDatos.add(btnBuscar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 175, 775, 290);
		getContentPane().add(scrollPane);

		tblProductos = new JTable();
		tblProductos.addKeyListener(this);
		tblProductos.addMouseListener(this);
		tblProductos.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblProductos);

		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO");
		modelo.addColumn("NOMBRE");
		modelo.addColumn("CATEGORÍA");
		modelo.addColumn("PRECIO");
		modelo.addColumn("STOCK");
		modelo.addColumn("STOCK MÍN.");
		tblProductos.setModel(modelo);

		ajustarAnchoColumnas();
		listar();
		habilitarEntradas(true);
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnAdicionar) {
			actionPerformedBtnAdicionar(arg0);
		}
		if (arg0.getSource() == btnModificar) {
			actionPerformedBtnModificar(arg0);
		}
		if (arg0.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(arg0);
		}
		if (arg0.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(arg0);
		}
		if (arg0.getSource() == btnBuscar) {
			actionPerformedBtnBuscar(arg0);
		}
	}

	protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
		String nombre = leerNombre();
		String categoria = leerCategoria();

		if (!txtCodigo.getText().trim().matches("\\d{4}")) {
			error("El CÓDIGO debe tener 4 dígitos", txtCodigo);
			return;
		}
		int codigo = leerCodigo();

		if (nombre.isBlank() || nombre.isEmpty()) {
			error("Ingrese NOMBRE correcto", txtNombre);
			return;
		}
		if (MenuPrincipal.productos.buscar(codigo) != null) {
			error("El CÓDIGO " + codigo + " ya existe", txtCodigo);
			return;
		}

		double precio;
		int stock;
		int stockMinimo;
		try {
			precio = leerPrecio();
			stock = leerStock();
			stockMinimo = leerStockMinimo();
		} catch (NumberFormatException e) {
			mensaje("PRECIO, STOCK y STOCK MÍNIMO deben ser numéricos.");
			return;
		}
		if (precio < 0 || stock < 0 || stockMinimo < 0) {
			mensaje("Los valores no pueden ser negativos.");
			return;
		}

		Producto nuevo = new Producto(codigo, nombre, categoria, precio, stock, stockMinimo);
		MenuPrincipal.productos.adicionar(nuevo);
		MenuPrincipal.productos.grabarProductos();
		listar();
		limpieza();
	}

	protected void actionPerformedBtnModificar(ActionEvent arg0) {
		int filaSeleccionada = tblProductos.getSelectedRow();
		String nombre = "";
		String categoria = "";
		double precio = 0.0;
		int stock = 0;
		int stockMinimo = 0;

		// No seleccionó una fila
		if (filaSeleccionada == -1) {
			mensaje("Seleccione un producto de la tabla.");
			return;
		}
		
		Producto productoSeleccionado = MenuPrincipal.productos.obtener(filaSeleccionada);

		nombre = leerNombre();
		categoria = leerCategoria();

		if (nombre.isBlank() || nombre.isEmpty()) {
			error("Ingrese NOMBRE correcto", txtNombre);
			return;
		}

		try {
			precio = leerPrecio();
			stock = leerStock();
			stockMinimo = leerStockMinimo();
		} catch (NumberFormatException e) {
			mensaje("PRECIO, STOCK y STOCK MÍNIMO deben ser numéricos.");
			return;
		}
		
		if (precio < 0 || stock < 0 || stockMinimo < 0) {
			mensaje("Los valores no pueden ser negativos.");
			return;
		}

		productoSeleccionado.setNombre(nombre);
		productoSeleccionado.setCategoria(categoria);
		productoSeleccionado.setPrecio(precio);
		productoSeleccionado.setStock(stock);
		productoSeleccionado.setStockMinimo(stockMinimo);
		MenuPrincipal.productos.grabarProductos();
		listar();
	}

	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		int filaSeleccionada = tblProductos.getSelectedRow();
		// No seleccionó una fila
		if (filaSeleccionada == -1) {
			mensaje("Seleccione un producto de la tabla.");
			return;
		}
		Producto productoSeleccionado = MenuPrincipal.productos.obtener(filaSeleccionada);
		int codigoProductoSeleccionado = productoSeleccionado.getCodProducto();

		// No se puede eliminar un producto que esté en un pedido activo (estado 0 o 1)
		if (MenuPrincipal.pedidos.productoEnPedidoActivo(codigoProductoSeleccionado)) {
			mensaje("No se puede eliminar: el producto está en un pedido activo.");
			return;
		}

		int ok = confirmar("¿ Desea eliminar el producto con código " + codigoProductoSeleccionado + " ?");
		if (ok == JOptionPane.YES_OPTION) {
			MenuPrincipal.productos.eliminar(productoSeleccionado);
			MenuPrincipal.productos.grabarProductos();
			listar();
			obtenerDatosDeFila();
		}
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		tblProductos.clearSelection();
		habilitarEntradas(true);
		limpieza();
	}

	protected void actionPerformedBtnBuscar(ActionEvent arg0) {
		String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre del producto:", "Buscar Producto",
				JOptionPane.QUESTION_MESSAGE);
		if (nombre == null || nombre.trim().isEmpty()) {
			return;
		}
		nombre = nombre.trim().toLowerCase();
		// Buscar en la lista el producto cuyo nombre contenga el texto ingresado
		for (int i = 0; i < MenuPrincipal.productos.tamaño(); i++) {
			Producto x = MenuPrincipal.productos.obtener(i);
			if (x.getNombre().toLowerCase().contains(nombre)) {
				tblProductos.setRowSelectionInterval(i, i);
				tblProductos.scrollRectToVisible(tblProductos.getCellRect(i, 0, true));
				obtenerDatosDeFila();
				return;
			}
		}
		mensaje("No se encontró un producto con nombre: " + nombre);
	}

	// Eventos del teclado (navegación en la tabla)
	public void keyPressed(KeyEvent arg0) {
	}

	public void keyReleased(KeyEvent arg0) {
		arg0.consume();
		habilitarEntradas(true);
		obtenerDatosDeFila();
		// El código de un producto existente no se modifica
		txtCodigo.setEditable(tblProductos.getSelectedRow() == -1);
	}

	public void keyTyped(KeyEvent arg0) {
	}

	// Eventos del mouse (clic en la tabla)
	public void mouseClicked(MouseEvent arg0) {
		if (arg0.getSource() == tblProductos) {
			mouseClickedTblProductos(arg0);
		}
	}

	protected void mouseClickedTblProductos(MouseEvent arg0) {
		habilitarEntradas(true);
		obtenerDatosDeFila();
		// El código de un producto existente no se modifica
		txtCodigo.setEditable(tblProductos.getSelectedRow() == -1);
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
	private void ajustarAnchoColumnas() {
		TableColumnModel tcm = tblProductos.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(12)); // codigo
		tcm.getColumn(1).setPreferredWidth(anchoColumna(28)); // nombre
		tcm.getColumn(2).setPreferredWidth(anchoColumna(20)); // categoria
		tcm.getColumn(3).setPreferredWidth(anchoColumna(13)); // precio
		tcm.getColumn(4).setPreferredWidth(anchoColumna(13)); // stock
		tcm.getColumn(5).setPreferredWidth(anchoColumna(14)); // stock minimo
	}

	private void listar() {
		modelo.setRowCount(0);
		Producto x;
		for (int i = 0; i < MenuPrincipal.productos.tamaño(); i++) {
			x = MenuPrincipal.productos.obtener(i);
			Object[] fila = { x.getCodProducto(),
					x.getNombre(),
					x.getCategoria(),
					x.getPrecio(),
					x.getStock(),
					x.getStockMinimo() };
			modelo.addRow(fila);
		}
	}

	// Solo carga los datos de la fila seleccionada a los textfields
	// (o limpia si no hay selección). No toca la editabilidad.
	private void obtenerDatosDeFila() {
		int fila = tblProductos.getSelectedRow();
		if (MenuPrincipal.productos.tamaño() == 0 || fila == -1) {
			limpieza();
		} else {
			Producto x = MenuPrincipal.productos.obtener(fila);
			txtCodigo.setText("" + x.getCodProducto());
			txtNombre.setText(x.getNombre());
			cmbCategoria.setSelectedItem(x.getCategoria());
			txtPrecio.setText("" + x.getPrecio());
			txtStock.setText("" + x.getStock());
			txtStockMinimo.setText("" + x.getStockMinimo());
			lblAlerta.setVisible(x.getStock() <= x.getStockMinimo());
		}
	}

	private void limpieza() {
		txtCodigo.setText("");
		txtNombre.setText("");
		cmbCategoria.setSelectedIndex(0);
		txtPrecio.setText("");
		txtStock.setText("");
		txtStockMinimo.setText("");
		lblAlerta.setVisible(false);
		txtCodigo.requestFocus();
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

	private void habilitarEntradas(boolean habilitar) {
		txtCodigo.setEditable(habilitar);
		txtNombre.setEditable(habilitar);
		cmbCategoria.setEnabled(habilitar);
		txtPrecio.setEditable(habilitar);
		txtStock.setEditable(habilitar);
		txtStockMinimo.setEditable(habilitar);
	}

	// Métodos que retornan valor
	private int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}

	private String leerNombre() {
		return txtNombre.getText().trim();
	}

	private String leerCategoria() {
		return (String) cmbCategoria.getSelectedItem();
	}

	private double leerPrecio() {
		return Double.parseDouble(txtPrecio.getText().trim());
	}

	private int leerStock() {
		return Integer.parseInt(txtStock.getText().trim());
	}

	private int leerStockMinimo() {
		return Integer.parseInt(txtStockMinimo.getText().trim());
	}

	private int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}

	private int confirmar(String s) {
		return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
	}
}
