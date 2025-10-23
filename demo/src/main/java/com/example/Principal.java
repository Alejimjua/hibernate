package com.example;

public class Principal {
 
	public static void main(String[] args) {
		Usuario usuario1 = new Usuario("paco", "9876");
		
		FactoryCRUD.crear(usuario1);
	    FactoryCRUD.leer();
		
//		Usuario usuario4 = FactoryCRUD.get(1);
//		System.out.println("El ID del usuario es: " + usuario4.getId() +
//						   ", su nombre: " + usuario4.getNombre() +
//						   " y su DNI: " + usuario4.getClave());
		
		//Coger el último id de la tabla
//		Integer idMax = FactoryCRUD.getMaxId();
//		System.out.println("El IDMaximo es: " + idMax);
//	
//		Usuario usuario2 = new Usuario(idMax, "Javier", "36587");
//		FactoryCRUD.actualizar(usuario2);
//		FactoryCRUD.leer();
		
//		FactoryCRUD.actualizar(usuario4);
		
//		
//		Usuario usuario3 = FactoryCRUD.get(3);
//		FactoryCRUD.eliminar(usuario3);
//		FactoryCRUD.leer();
	}
}
