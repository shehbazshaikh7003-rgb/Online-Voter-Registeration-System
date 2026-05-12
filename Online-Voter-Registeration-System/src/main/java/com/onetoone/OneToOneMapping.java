package com.onetoone;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneMapping {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session s = sf.openSession();

		Transaction tr = s.beginTransaction();

		VotingCard vc1 = new VotingCard(1234, "Pune");

		VotingCard vc2 = new VotingCard(5678, "Amravati");

		Address add1 = new Address(411052, "karve nagar") ; 
		
//		Person p1 = new Person(1, "raj", vc1, add1);
		
//		Person p2 = new Person(2, "neha", vc1, add1); // error because of vc1
		
		Person p3 = new Person(2, "neha", vc2, add1);

		s.save(p3);

		tr.commit();

		s.close();
// one to 
	}
}
