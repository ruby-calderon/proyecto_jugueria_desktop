package arreglos;

import clases.Cancelacion;

import java.util.ArrayList;
import java.io.*;

public class ArregloCancelaciones {

	//  Atributo privado: único, una ArrayList del tipo de la entidad
	private ArrayList<Cancelacion> cancelaciones;

	//  Constructor
	public ArregloCancelaciones() {
		cancelaciones = new ArrayList<Cancelacion>();
	}

	//  Operaciones públicas básicas
	public void adicionar(Cancelacion x) {
		cancelaciones.add(x);
	}

	public int tamaño() {
		return cancelaciones.size();
	}

	public Cancelacion obtener(int i) {
		return cancelaciones.get(i);
	}

	public Cancelacion buscar(int numCancelacion) {
		Cancelacion x;
		for (int i = 0; i < tamaño(); i++) {
			x = obtener(i);
			if (x.getNumCancelacion() == numCancelacion)
				return x;
		}
		return null;
	}

	public void eliminar(Cancelacion x) {
		cancelaciones.remove(x);
	}

	//  Persistencia en archivo de texto (separador ';')
	public void grabarCancelaciones() {
		try {
			PrintWriter pw;
			Cancelacion x;
			String linea;
			pw = new PrintWriter(new FileWriter("src/archivos/cancelaciones.txt"));
			for (int i = 0; i < tamaño(); i++) {
				x = obtener(i);
				linea = x.getNumCancelacion() + ";" +
						x.getNumPedido() + ";" +
						x.getMotivo() + ";" +
						x.getFecha() + ";" +
						x.getHora();
				pw.println(linea);
			}
			pw.close();
		} catch (Exception e) {
		}
	}

	public void cargarCancelaciones() {
		try {
			BufferedReader br;
			String linea;
			String[] s;
			int numCancelacion, numPedido;
			String motivo, fecha, hora;
			br = new BufferedReader(new FileReader("src/archivos/cancelaciones.txt"));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				numCancelacion = Integer.parseInt(s[0]);
				numPedido = Integer.parseInt(s[1]);
				motivo = s[2];
				fecha = s[3];
				hora = s[4];
				adicionar(new Cancelacion(numCancelacion, numPedido, motivo, fecha, hora));
			}
			br.close();
		} catch (Exception e) {
		}
	}

	//  Operaciones públicas complementarias
	public int numeroCorrelativo() {
		if (tamaño() == 0)
			return 200001;
		else
			return obtener(tamaño() - 1).getNumCancelacion() + 1;
	}
}
