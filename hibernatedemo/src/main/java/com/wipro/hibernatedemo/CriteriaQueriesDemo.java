package com.wipro.hibernatedemo;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import com.wipro.hibernatedemo.entity.Products;


public class CriteriaQueriesDemo {

	public static void main(String[] args) {
		
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		
      Criteria cq = session.createCriteria(Products.class);
      
      cq.add(Restrictions.ge("salary",30000.0));
      List list = cq.list();
      System.out.println();
	}

}
