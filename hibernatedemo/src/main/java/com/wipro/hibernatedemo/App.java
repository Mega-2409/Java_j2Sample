package com.wipro.hibernatedemo;

import java.io.Serializable;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.wipro.hibernatedemo.entity.Products;


public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        SessionFactory  sessionFactory =			HibernateUtil.getSessionFactory();
        
    	Session session =	      sessionFactory.openSession();
    	
    		System.out.println(session);
    		
    		
    	Transaction tx =	    session.beginTransaction();
    	
        Products pr = new Products();
        pr.setPid(112); pr.setPname("Phone");pr.setCost(50000);
        
        Serializable ser = session.save(pr);
        
        System.out.println("Record inserted with id "+ ser);
        
        tx.commit();
    }
}
