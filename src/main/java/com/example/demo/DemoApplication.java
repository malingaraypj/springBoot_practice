package com.example.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		
		Student s1 = new Student();
		s1.setName("Malinga");
		s1.setAge(22);
		s1.setRollNo(101);

		Configuration cfg = new Configuration();
		cfg.configure("hibrenate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		session.persist(s1);

		System.out.println(s1);

		transaction.commit();
		session.close();
		sf.close();
	}

}
