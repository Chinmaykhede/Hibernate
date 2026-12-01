package com.rays.hbl;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestHQLCount {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session session = sf.openSession();

		Query q = session.createQuery("select count(*) from UserDTO");

		List list = q.list();

		Iterator it = list.iterator();

		while (it.hasNext()) {

			Object dto = (Object) it.next();
			System.out.println(dto);
		}
		session.close();

	}

}
