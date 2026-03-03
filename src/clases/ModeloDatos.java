package clases;

import java.util.HashMap;
import entidades.Estudiante;


public class ModeloDatos {
	
	HashMap<String, Estudiante> estudiantesMap;

	public ModeloDatos() {
		estudiantesMap = new HashMap<String, Estudiante>();
	}
	
	public Estudiante consultaEstudiante(String documento) {
	    return estudiantesMap.get(documento);
	}

	public String registrarEstudiante(Estudiante est) {
		if (!estudiantesMap.containsKey(est.getDocumento())) {
		    estudiantesMap.put(est.getDocumento(), est);
			return "ok";
		} else {
			return "Estudiante existente";
		}
	}


	public String imprimirListaEstudiantes() {
		String msj = "DATOS ESTUDIANTES\n";
		for (Estudiante estudiante : estudiantesMap.values()) {
			msj += "Nombre: " + estudiante.getNombre() + ", Materia: " + estudiante.getMateria()

					+ "\n";

			msj += "Nota1: " + estudiante.getNota1() + ", Nota2: " + estudiante.getNota2() + ", ";
			msj += "Nota3: " + estudiante.getNota3() + ", Promedio:" + estudiante.getPromedio() + "\n";
		}
		System.out.println(msj);
		return msj;
	}
	
	public boolean eliminarEstudiante(String documento) {
	    if (estudiantesMap.containsKey(documento)) {
	        estudiantesMap.remove(documento);
	        return true;
	    }
	    return false;
	}
	
	public boolean actualizarEstudiante(Estudiante est) {
	    if (estudiantesMap.containsKey(est.getDocumento())) {
	        estudiantesMap.put(est.getDocumento(), est);
	        return true;
	    }
	    return false;
	}
	    
	}

