package arreglos;

import clases.Pedido;
import clases.ItemPedido;

import java.util.ArrayList;
import java.io.*;

public class ArregloPedidos {

	//  Atributo privado: único, una ArrayList del tipo de la entidad
	private ArrayList<Pedido> pedidos;

	//  Constructor
	public ArregloPedidos() {
		pedidos = new ArrayList<Pedido>();
	}

	//  Operaciones públicas básicas
	public void adicionar(Pedido x) {
		pedidos.add(x);
	}

	public int tamaño() {
		return pedidos.size();
	}

	public Pedido obtener(int i) {
		return pedidos.get(i);
	}

	public Pedido buscar(int numPedido) {
		Pedido x;
		for (int i = 0; i < tamaño(); i++) {
			x = obtener(i);
			if (x.getNumPedido() == numPedido)
				return x;
		}
		return null;
	}

	public void eliminar(Pedido x) {
		pedidos.remove(x);
	}

	//  Indica si un cliente tiene algún pedido en estado pendiente (estado == 0)
	public boolean clienteTienePedidoPendiente(int codCliente) {
		Pedido p;
		for (int i = 0; i < tamaño(); i++) {
			p = obtener(i);
			if (p.getCodCliente() == codCliente && p.getEstado() == 0)
				return true;
		}
		return false;
	}

	//  Indica si un producto está incluido en algún pedido activo
	//  (pendiente = estado 0 o entregado = estado 1)
	public boolean productoEnPedidoActivo(int codProducto) {
		Pedido p;
		ItemPedido it;
		for (int i = 0; i < tamaño(); i++) {
			p = obtener(i);
			if (p.getEstado() == 0 || p.getEstado() == 1) {
				for (int j = 0; j < p.getItems().size(); j++) {
					it = p.getItems().get(j);
					if (it.getCodProducto() == codProducto)
						return true;
				}
			}
		}
		return false;
	}

	//  Operaciones públicas complementarias
	public int numeroCorrelativo() {
		if (tamaño() == 0)
			return 100001;
		else
			return obtener(tamaño() - 1).getNumPedido() + 1;
	}

	//  Persistencia en dos archivos:
	//    pedidos.txt        -> cabecera: numPedido;codCliente;total;fecha;hora;estado
	//    items_pedido.txt   -> detalle:  numPedido;codProducto;cantidad;subtotal
	public void grabarPedidos() {
		try {
			PrintWriter pw;
			Pedido p;
			String linea;
			//  Cabecera
			pw = new PrintWriter(new FileWriter("src/archivos/pedidos.txt"));
			for (int i = 0; i < tamaño(); i++) {
				p = obtener(i);
				linea = p.getNumPedido() + ";" +
						p.getCodCliente() + ";" +
						p.getTotal() + ";" +
						p.getFecha() + ";" +
						p.getHora() + ";" +
						p.getEstado();
				pw.println(linea);
			}
			pw.close();
			//  Detalle
			pw = new PrintWriter(new FileWriter("src/archivos/items_pedido.txt"));
			for (int i = 0; i < tamaño(); i++) {
				p = obtener(i);
				for (int j = 0; j < p.getItems().size(); j++) {
					ItemPedido it = p.getItems().get(j);
					linea = p.getNumPedido() + ";" +
							it.getCodProducto() + ";" +
							it.getCantidad() + ";" +
							it.getSubtotal();
					pw.println(linea);
				}
			}
			pw.close();
		} catch (Exception e) {
		}
	}

	public void cargarPedidos() {
		try {
			BufferedReader br;
			String linea;
			String[] s;
			//  Cabecera: crea cada pedido con lista de items vacía
			int numPedido, codCliente, estado;
			double total;
			String fecha, hora;
			br = new BufferedReader(new FileReader("src/archivos/pedidos.txt"));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				numPedido = Integer.parseInt(s[0]);
				codCliente = Integer.parseInt(s[1]);
				total = Double.parseDouble(s[2]);
				fecha = s[3];
				hora = s[4];
				estado = Integer.parseInt(s[5]);
				adicionar(new Pedido(numPedido, codCliente, new ArrayList<ItemPedido>(), total, fecha, hora, estado));
			}
			br.close();
			//  Detalle: engancha cada item a su pedido por numPedido
			int codProducto, cantidad;
			double subtotal;
			Pedido p;
			ItemPedido it;
			br = new BufferedReader(new FileReader("src/archivos/items_pedido.txt"));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				numPedido = Integer.parseInt(s[0]);
				codProducto = Integer.parseInt(s[1]);
				cantidad = Integer.parseInt(s[2]);
				subtotal = Double.parseDouble(s[3]);
				p = buscar(numPedido);
				if (p != null) {
					it = new ItemPedido(codProducto, cantidad, subtotal);
					p.getItems().add(it);
				}
			}
			br.close();
		} catch (Exception e) {
		}
	}
}
