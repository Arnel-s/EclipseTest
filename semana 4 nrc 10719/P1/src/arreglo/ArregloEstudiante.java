package arreglo;

import java.util.ArrayList;

import clase.Estudiante;
public class ArregloEstudiante {
	private ArrayList<Estudiante>estu;
	public  ArregloEstudiante() {
		estu = new ArrayList<Estudiante>();
		Adicionar(new Estudiante(1020, "Pepito",12.5, 13));
		Adicionar(new Estudiante(3040, "Anita", 14, 15.5));
		Adicionar(new Estudiante(9090, "Juanita",13, 17.5));
		
	}

	public void Adicionar( Estudiante x ) {
		estu.add(x);
	}
	
	public int Tamaño() {
		return estu.size();
	}
	
	public Estudiante Obtener(int x) {
		return estu.get(x);
	}
	
	public double PromedioGeneral() {
		double suma = 0.0;
		for ( int i=0; i < Tamaño(); i++) {
			suma+= Obtener(i).Promedio();
		}
		return suma/Tamaño();
	}
	
	public Estudiante Buscar (int cod) {
		for(int i = 0; i <Tamaño(); i++) {
			if(Obtener(i).getCod()== cod) return Obtener(i);
		}
		return null;
	}
	
	public void Eliminar(Estudiante x ) {
		estu.remove(x);
	}

}
