package com.example;

import java.util.List;
 
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
 
 
 
public class FactoryCRUD {
 
	private static Session getSession() {
		/*Usando addAnotatedClass(Usuario.class) ya estamos diciendole a Hibernate cual es la
		 * clase que tiene que mapear*/
		SessionFactory sessionFactory = new Configuration().addAnnotatedClass(Usuario.class).configure().buildSessionFactory();
 
		/*Sin addAnotatedClass(Usuario.class) le tenemos que decir a Hibernate el paquete
		 * donde esta la clase que tiene que mapear, en el fichero de configuracion.*/
//		SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
		Session session = sessionFactory.openSession();
		return session;
	}
 
	public static void crear(Usuario u) {
		Session sessionObj = getSession();
 
		Transaction tx = sessionObj.beginTransaction();
 
		sessionObj.persist(u);
 
		tx.commit();
 
		sessionObj.close();
 
		System.out.println(
				"Usuario con ID: " + u.getId() + " - Nombre: " + u.getNombre() + " - y Contraseña: " + u.getClave()
						+ " - se ha insertado correctamente en la tabla.");
	}
 
	public static List<Usuario> leer() {
		/*
		 * Podemos expresar así la consulta o también indicando directamente el nombre
		 * de la clase POJO: "FROM Usuario";
		 */
		String consulta = "FROM " + Usuario.class.getName();
 
		Session ss = getSession();
		
		Query<Usuario> query = ss.createQuery(consulta, Usuario.class);
		List<Usuario> listaResultado = query.list();
 
//		List<Usuario> listaResultado = ss.createQuery(consulta, Usuario.class).list();
 
		for (Usuario u : listaResultado) {
			System.out.println(u.getId() + " - " + u.getNombre() + " - " + u.getClave());
		}
		
		ss.close();
		return listaResultado;
	}
	
	public static Usuario get(int id) {
		Session session = getSession();
		
		Usuario u = session.find(Usuario.class, id);
		
		session.close();
		return u;		
	}
	
	//Seleccionamos de la tabla users, entidad Usuario, el id de mayor valor, para poder actualizar y eliminar
	//String hql = "SELECT MAX(u.id) FROM User u";
	
	public static Integer getMaxId() {
	
		String hql = "SELECT MAX(id) FROM Usuario";
		
		Session session = getSession();
		
		Query<Integer> query = session.createQuery(hql, Integer.class);
		
		Integer maxId = query.uniqueResult();
		session.close();
		
		return maxId;
	}
 
	public static void actualizar(Usuario u) {
		Session sessionObj = getSession();
		Transaction transObj = sessionObj.beginTransaction();
		/* Actualizamos el objeto */
		u.setNombre("Francisco Javier");
		u.setClave("1234");
		
		sessionObj.merge(u);
 
		transObj.commit();
		sessionObj.close();
		System.out.println("Actualizado correctamente el usuario de id: " + u.getId());
	}
 
	public static void eliminar(Usuario u) {
		
		Session sessionObj = getSession();
		Transaction transObj = sessionObj.beginTransaction();
		
		sessionObj.remove(u);
		
		transObj.commit();
		
		sessionObj.close();
		
		System.out.println("Eliminado correctamente el usuario de id: " + u.getId());
	}
 
}