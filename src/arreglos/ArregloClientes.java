package arreglos;

import clases.Cliente;

import java.util.ArrayList;
import java.io.*;

public class ArregloClientes {

	//  Atributo privado: único, una ArrayList del tipo de la entidad
	private ArrayList<Cliente> clientes;

	//  Constructor: crea la lista vacía
	public ArregloClientes() {
		clientes = new ArrayList<Cliente>();
	}

	//  Verifica que exista el Cliente General (código 300000) en la posición 0
	public void verificarClienteGeneral() {
		if (buscar(300000) == null)
			clientes.add(0, new Cliente(300000, "Cliente", "General", "00000000", "000000000"));
	}

	//  Operaciones públicas básicas
	public void adicionar(Cliente x) {
		clientes.add(x);
	}

	public int tamaño() {
		return clientes.size();
	}

	public Cliente obtener(int i) {
		return clientes.get(i);
	}

	public Cliente buscar(int codCliente) {
		Cliente x;
		for (int i = 0; i < tamaño(); i++) {
			x = obtener(i);
			if (x.getCodCliente() == codCliente)
				return x;
		}
		return null;
	}

	public Cliente buscarPorDni(String dni) {
		Cliente x;
		for (int i = 0; i < tamaño(); i++) {
			x = obtener(i);
			if (x.getDni().equals(dni))
				return x;
		}
		return null;
	}

	public void eliminar(Cliente x) {
		clientes.remove(x);
	}

	//  Operaciones públicas complementarias
	//  La lista nunca está vacía: siempre tiene el Cliente General en la posición 0.
	//  Si solo está el General, el primer cliente real es 300001;
	//  en otro caso, el último cliente tiene el mayor código.
	public int codigoCorrelativo() {
		if (tamaño() <= 1)
			return 300001;
		else
			return obtener(tamaño() - 1).getCodCliente() + 1;
	}

	//  Persistencia en archivo de texto (separador ';')
	public void grabarClientes() {
		try {
			PrintWriter pw;
			Cliente x;
			String linea;
			pw = new PrintWriter(new FileWriter("src/archivos/clientes.txt"));
			for (int i = 0; i < tamaño(); i++) {
				x = obtener(i);
				linea = x.getCodCliente() + ";" +
						x.getNombres() + ";" +
						x.getApellidos() + ";" +
						x.getDni() + ";" +
						x.getCelular();
				pw.println(linea);
			}
			pw.close();
		} catch (Exception e) {
		}
	}

	public void cargarClientes() {
		try {
			BufferedReader br;
			String linea;
			String[] s;
			int codCliente;
			String nombres, apellidos, dni, celular;
			br = new BufferedReader(new FileReader("src/archivos/clientes.txt"));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				codCliente = Integer.parseInt(s[0]);
				nombres = s[1];
				apellidos = s[2];
				dni = s[3];
				celular = s[4];
				adicionar(new Cliente(codCliente, nombres, apellidos, dni, celular));
			}
			br.close();
		} catch (Exception e) {
		}
	}
}
