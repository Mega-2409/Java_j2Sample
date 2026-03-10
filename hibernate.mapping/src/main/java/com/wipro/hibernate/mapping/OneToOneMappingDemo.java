package com.wipro.hibernate.mapping;

import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wipro.hibernate.mapping.entity.Address;
import com.wipro.hibernate.mapping.entity.Student;

public class OneToOneMappingDemo {

	public static void main(String[] args) {

		Session session = HibernateUtil.getSessionFactory().openSession();

		// Uni directional one to one  injecting addr object into student
		
		
		
		//Address addr = new Address(10,"Hyderabad") 
		/*Address addr6 = new Address(80,"Nepal");
		
		Student student5 = new Student(111, "ria", addr6);
		
		 */

		// bi directional address injects student

		
		 
		
	  Address address2 = new Address();
		  
		
	address2.setAddressId(70); address2.setCity("Mumbai");
		  
		  Student student2 = new Student(102, "rich",address2);
		  
		  address2.setStudent(student2);   
		 
		
		Transaction tr = session.beginTransaction();

		session.persist(student2); 
		
	    session.persist(address2);// insert student obj

		tr.commit();

	}

}