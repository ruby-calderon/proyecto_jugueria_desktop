package gui;

import clases.Cliente;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;

public class MantenimientoClientes extends JDialog implements ActionListener, KeyListener, MouseListener {

	private static final long serialVersionUID = 1L;

	private JPanel pnlDatos;
	private JLabel lblCodigo;
	private JLabel lblNombres;
	private JLabel lblApellidos;
	private JLabel lblDni;
	private JLabel lblCelular;
	private JTextField txtCodigo;
	private JTextField txtNombres;
	private JTextField txtApellidos;
	private JTextField txtDni;
	private JTextField txtCelular;
	private JScrollPane scrollPane;
	private JButton btnAdicionar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnLimpiar;
	private JButton btnBuscar;
	private JTable tblClientes;
	private DefaultTableModel modelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MantenimientoClientes dialog = new MantenimientoClientes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MantenimientoClientes() {
		setResizable(false);
		setTitle("Mantenimiento | Cliente");
		setBounds(100, 100, 810, 520);
		getContentPane().setLayout(null);
		getContentPane().setBackground(new Color(254, 252, 245));

		pnlDatos = new JPanel();
		pnlDatos.setBorder(new TitledBorder("Datos del Cliente"));
		pnlDatos.setBounds(10, 10, 775, 155);
		pnlDatos.setLayout(null);
		pnlDatos.setBackground(new Color(254, 252, 245));
		getContentPane().add(pnlDatos);

		lblCodigo = new JLabel("Código");
		lblCodigo.setBounds(10, 25, 110, 23);
		pnlDatos.add(lblCodigo);

		lblNombres = new JLabel("Nombres");
		lblNombres.setBounds(10, 50, 70, 23);
		pnlDatos.add(lblNombres);

		lblApellidos = new JLabel("Apellidos");
		lblApellidos.setBounds(10, 75, 70, 23);
		pnlDatos.add(lblApellidos);

		lblDni = new JLabel("DNI");
		lblDni.setBounds(330, 25, 70, 23);
		pnlDatos.add(lblDni);

		lblCelular = new JLabel("Celular");
		lblCelular.setBounds(330, 50, 70, 23);
		pnlDatos.add(lblCelular);

		txtCodigo = new JTextField();
		txtCodigo.setBounds(90, 25, 86, 23);
		pnlDatos.add(txtCodigo);
		txtCodigo.setEditable(false);
		txtCodigo.setColumns(10);

		txtNombres = new JTextField();
		txtNombres.setBounds(90, 50, 230, 23);
		pnlDatos.add(txtNombres);
		txtNombres.setEditable(false);
		txtNombres.setColumns(10);

		txtApellidos = new JTextField();
		txtApellidos.setBounds(90, 75, 230, 23);
		pnlDatos.add(txtApellidos);
		txtApellidos.setEditable(false);
		txtApellidos.setColumns(10);

		txtDni = new JTextField();
		txtDni.setBounds(410, 25, 86, 23);
		pnlDatos.add(txtDni);
		txtDni.setEditable(false);
		txtDni.setColumns(10);

		txtCelular = new JTextField();
		txtCelular.setBounds(410, 50, 110, 23);
		pnlDatos.add(txtCelular);
		txtCelular.setEditable(false);
		txtCelular.setColumns(10);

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

		tblClientes = new JTable();
		tblClientes.addKeyListener(this);
		tblClientes.addMouseListener(this);
		tblClientes.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblClientes);

		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO");
		modelo.addColumn("NOMBRES");
		modelo.addColumn("APELLIDOS");
		modelo.addColumn("DNI");
		modelo.addColumn("CELULAR");
		tblClientes.setModel(modelo);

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
		String nombres = leerNombres();
		String apellidos = leerApellidos();
		String dni = leerDni();
		String celular = leerCelular();

		if (nombres.isBlank() || nombres.isEmpty()) {
			error("Ingrese NOMBRES correctos", txtNombres);
			return;
		}
		if (apellidos.isBlank() || apellidos.isEmpty()) {
			error("Ingrese APELLIDOS correctos", txtApellidos);
			return;
		}
		if (dni.isBlank() || dni.isEmpty()) {
			error("Ingrese DNI correcto", txtDni);
			return;
		}
		if (celular.isBlank() || celular.isEmpty()) {
			error("Ingrese CELULAR correcto", txtCelular);
			return;
		}
		if (MenuPrincipal.clientes.buscarPorDni(dni) != null) {
			error("El DNI " + dni + " ya existe", txtDni);
			return;
		}

		int codigo = MenuPrincipal.clientes.codigoCorrelativo();
		Cliente nuevo = new Cliente(codigo, nombres, apellidos, dni, celular);
		MenuPrincipal.clientes.adicionar(nuevo);
		MenuPrincipal.clientes.grabarClientes();
		listar();
		limpieza();
	}

	protected void actionPerformedBtnModificar(ActionEvent arg0) {
		int filaSeleccionada = tblClientes.getSelectedRow();
		if (filaSeleccionada == -1) {
			mensaje("Seleccione un cliente de la tabla.");
			return;
		}
		Cliente clienteSeleccionado = MenuPrincipal.clientes.obtener(filaSeleccionada);
		if (clienteSeleccionado.getCodCliente() == 300000) {
			mensaje("El Cliente General no se puede modificar.");
			return;
		}

		String nombres = leerNombres();
		String apellidos = leerApellidos();
		String dni = leerDni();
		String celular = leerCelular();

		if (nombres.isBlank() || nombres.isEmpty()) {
			error("Ingrese NOMBRES correctos", txtNombres);
			return;
		}
		if (apellidos.isBlank() || apellidos.isEmpty()) {
			error("Ingrese APELLIDOS correctos", txtApellidos);
			return;
		}
		if (celular.isBlank() || celular.isEmpty()) {
			error("Ingrese CELULAR correcto", txtCelular);
			return;
		}

		clienteSeleccionado.setNombres(nombres);
		clienteSeleccionado.setApellidos(apellidos);
		clienteSeleccionado.setDni(dni);
		clienteSeleccionado.setCelular(celular);
		MenuPrincipal.clientes.grabarClientes();
		listar();
	}

	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		int filaSeleccionada = tblClientes.getSelectedRow();
		// No selecciono una fila
		if (filaSeleccionada == -1) {
			mensaje("Seleccione un cliente de la tabla.");
			return;
		}

		Cliente clienteSeleccionado = MenuPrincipal.clientes.obtener(filaSeleccionada);
		int codigoClienteSeleccionado = clienteSeleccionado.getCodCliente();

		// Si el cliente seleccionado es el cliente General con codigo 300000 no se elimina
		if (codigoClienteSeleccionado == 300000) {
			mensaje("No se puede eliminar al Cliente General.");
			return;
		}

		// Verificamos que no tenga pedidos pendientes (estado == 0)
		if (MenuPrincipal.pedidos.clienteTienePedidoPendiente(codigoClienteSeleccionado)) {
			mensaje("No se puede eliminar: el cliente tiene un pedido pendiente.");
			return;
		}

		int ok = confirmar("¿ Desea eliminar el cliente con código " + codigoClienteSeleccionado + " ?");
		if (ok == JOptionPane.YES_OPTION) {
			MenuPrincipal.clientes.eliminar(clienteSeleccionado);
			MenuPrincipal.clientes.grabarClientes();
			listar();
			obtenerDatosDeFila();
		}
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		tblClientes.clearSelection();
		habilitarEntradas(true);
		limpieza();
	}

	protected void actionPerformedBtnBuscar(ActionEvent arg0) {
		String dni = JOptionPane.showInputDialog(this, "Ingrese el DNI del cliente:", "Buscar Cliente",
				JOptionPane.QUESTION_MESSAGE);
		if (dni == null || dni.trim().isEmpty()) {
			return;
		}
		dni = dni.trim();
		// Buscar en la tabla la fila con ese DNI
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			Cliente x = MenuPrincipal.clientes.obtener(i);
			if (x.getDni().equals(dni)) {
				tblClientes.setRowSelectionInterval(i, i);
				tblClientes.scrollRectToVisible(tblClientes.getCellRect(i, 0, true));
				obtenerDatosDeFila();
				return;
			}
		}
		mensaje("No se encontró un cliente con DNI: " + dni);
	}

	// Eventos del teclado (navegación en la tabla)
	public void keyPressed(KeyEvent arg0) {
	}

	public void keyReleased(KeyEvent arg0) {
		arg0.consume();
		habilitarEntradas(true);
		obtenerDatosDeFila();
	}

	public void keyTyped(KeyEvent arg0) {
	}

	// Eventos del mouse (clic en la tabla)
	public void mouseClicked(MouseEvent arg0) {
		if (arg0.getSource() == tblClientes) {
			mouseClickedTblClientes(arg0);
		}
	}

	protected void mouseClickedTblClientes(MouseEvent arg0) {
		habilitarEntradas(true);
		obtenerDatosDeFila();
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
		TableColumnModel tcm = tblClientes.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(10)); // codigo
		tcm.getColumn(1).setPreferredWidth(anchoColumna(25)); // nombres
		tcm.getColumn(2).setPreferredWidth(anchoColumna(25)); // apellidos
		tcm.getColumn(3).setPreferredWidth(anchoColumna(15)); // dni
		tcm.getColumn(4).setPreferredWidth(anchoColumna(15)); // celular
	}

	private void listar() {
		modelo.setRowCount(0);
		Cliente x;
		for (int i = 0; i < MenuPrincipal.clientes.tamaño(); i++) {
			x = MenuPrincipal.clientes.obtener(i);
			Object[] fila = { x.getCodCliente(),
					x.getNombres(),
					x.getApellidos(),
					x.getDni(),
					x.getCelular() };
			modelo.addRow(fila);
		}
	}

	// Solo carga los datos de la fila seleccionada a los textfields
	// o limpia si no hay selección
	private void obtenerDatosDeFila() {
		int fila = tblClientes.getSelectedRow();
		if (MenuPrincipal.clientes.tamaño() == 0 || fila == -1) {
			limpieza();
		} else {
			Cliente x = MenuPrincipal.clientes.obtener(fila);
			txtCodigo.setText("" + x.getCodCliente());
			txtNombres.setText(x.getNombres());
			txtApellidos.setText(x.getApellidos());
			txtDni.setText(x.getDni());
			txtCelular.setText(x.getCelular());
		}
	}

	private void limpieza() {
		txtCodigo.setText("" + MenuPrincipal.clientes.codigoCorrelativo());
		txtNombres.setText("");
		txtApellidos.setText("");
		txtDni.setText("");
		txtCelular.setText("");
		txtNombres.requestFocus();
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
		txtNombres.setEditable(habilitar);
		txtApellidos.setEditable(habilitar);
		txtDni.setEditable(habilitar);
		txtCelular.setEditable(habilitar);
	}

	// Métodos que retornan valor
	private int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}

	private String leerNombres() {
		return txtNombres.getText().trim();
	}

	private String leerApellidos() {
		return txtApellidos.getText().trim();
	}

	private String leerDni() {
		return txtDni.getText().trim();
	}

	private String leerCelular() {
		return txtCelular.getText().trim();
	}

	private int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}

	private int confirmar(String s) {
		return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
	}
}
