package gui;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AcercaDe extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;

	private final JPanel contentPanel = new JPanel();
	private JLabel lblTitulo;
	private JLabel lblSub;
	private JLabel lblAnio;
	private JLabel lblLugar;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			AcercaDe dialog = new AcercaDe();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public AcercaDe() {
		setTitle("Acerca De");
		setResizable(false);
		setBounds(100, 100, 420, 280);
		getContentPane().setLayout(new BorderLayout());
		getContentPane().setBackground(new Color(254, 252, 245));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPanel.setBackground(new Color(254, 252, 245));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		lblTitulo = new JLabel("Juguería Sabor Tropical");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(105, 27, 320, 40);
		contentPanel.add(lblTitulo);

		lblSub = new JLabel("RUBY DAMARIS FENCO CALDERON");
		lblSub.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblSub.setBounds(119, 77, 320, 20);
		contentPanel.add(lblSub);

		lblAnio = new JLabel("2026");
		lblAnio.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblAnio.setBounds(185, 124, 100, 20);
		contentPanel.add(lblAnio);

		lblLugar = new JLabel("Chimbote, Perú");
		lblLugar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblLugar.setBounds(166, 155, 200, 20);
		contentPanel.add(lblLugar);

		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(new Color(100, 110, 120));
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setOpaque(true);
		btnCerrar.setBorderPainted(false);
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(160, 196, 100, 25);
		contentPanel.add(btnCerrar);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
	}

	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
}
