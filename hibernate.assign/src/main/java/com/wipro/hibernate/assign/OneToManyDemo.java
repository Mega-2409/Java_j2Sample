package com.wipro.hibernate.assign;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.wipro.hibernate.assign.entity.Customer;
import com.wipro.hibernate.assign.entity.Product;

public class OneToManyDemo {

    public static void main(String[] args) {

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction txn = session.beginTransaction();

        Product p1 = new Product(101, "Laptop");
        Product p2 = new Product(102, "Mobile");
        Product p3 = new Product(103, "Headset");

        Customer customer1 = new Customer();
        customer1.setCustomerId(1);
        customer1.setCustomerName("Mega");

        customer1.addProduct(p1);
        customer1.addProduct(p2);
        customer1.addProduct(p3);

        session.persist(customer1);

        txn.commit();
        session.close();
    }
}
