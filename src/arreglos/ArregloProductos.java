package arreglos;

import clases.Producto;

import java.util.ArrayList;
import java.io.*;

public class ArregloProductos {

	//  Atributo privado: único, una ArrayList del tipo de la entidad
	private ArrayList<Producto> productos;

	//  Constructor
	public ArregloProductos() {
		productos = new ArrayList<Producto>();
	}

	//  Operaciones públicas básicas
	public void adicionar(Producto x) {
		productos.add(x);
	}

	public int tamaño() {
		return productos.size();
	}

	public Producto obtener(int i) {
		return productos.get(i);
	}

	public Producto buscar(int codProducto) {
		Producto x;
		for (int i = 0; i < tamaño(); i++) {
			x = obtener(i);
			if (x.getCodProducto() == codProducto)
				return x;
		}
		return null;
	}

	public void eliminar(Producto x) {
		productos.remove(x);
	}

	//  Persistencia en archivo de texto (separador ';')
	public void grabarProductos() {
		try {
			PrintWriter pw;
			Producto x;
			String linea;
			pw = new PrintWriter(new FileWriter("src/archivos/productos.txt"));
			for (int i = 0; i < tamaño(); i++) {
				x = obtener(i);
				linea = x.getCodProducto() + ";" +
						x.getNombre() + ";" +
						x.getCategoria() + ";" +
						x.getPrecio() + ";" +
						x.getStock() + ";" +
						x.getStockMinimo();
				pw.println(linea);
			}
			pw.close();
		} catch (Exception e) {
		}
	}

	public void cargarProductos() {
		try {
			BufferedReader br;
			String linea;
			String[] s;
			int codProducto, stock, stockMinimo;
			String nombre, categoria;
			double precio;
			br = new BufferedReader(new FileReader("src/archivos/productos.txt"));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				codProducto = Integer.parseInt(s[0]);
				nombre = s[1];
				categoria = s[2];
				precio = Double.parseDouble(s[3]);
				stock = Integer.parseInt(s[4]);
				stockMinimo = Integer.parseInt(s[5]);
				adicionar(new Producto(codProducto, nombre, categoria, precio, stock, stockMinimo));
			}
			br.close();
		} catch (Exception e) {
		}
	}
}
