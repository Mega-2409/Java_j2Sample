package com.wipro.hibernate.assign;
import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wipro.hibernate.assign.entity.Author;
import com.wipro.hibernate.assign.entity.Book;




public class OneToOneDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
      

		/*
		 * Author author = new Author(1, "Robert Martin"); Book book = new Book(101,
		 * "Clean code", author);
		 */
        
        Author author = new Author();
        author.setAuthorId(10); author.setAuthorName("Charles");
        Book book = new Book(2,"Life",author);
        
        author.setBook(book);
        Transaction tx = session.beginTransaction();
        session.persist(author);
        session.persist(book);

        tx.commit();
        session.close();
    }
}
