package com.wipro.hibernate;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.wipro.hibernate.entity.Employee;


public class CriteriaQueriesDemo {

	public static void main(String[] args) {
		
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		
      Criteria cq = session.createCriteria(Employee.class);
      
      //cq.add(Restrictions.ge("salary",30000.0));
      
     // cq.add(Restrictions.between("salary",10000.0,70000.0));
      
      cq.setProjection(Projections.rowCount());
      
      List list = cq.list();
      System.out.println();
	}

}
