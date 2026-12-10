package com.rays.cache;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.rays.dto.UserDTO;

public class TestFirstLevel {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();

		Session session = sf.openSession();

		UserDTO dto1 = (UserDTO) session.get(UserDTO.class, 1);

		System.out.print(dto1.getId());
		System.out.print("\t" + dto1.getFirstName());
		System.out.print("\t" + dto1.getLastName());
		System.out.print("\t" + dto1.getLogin());
		System.out.print("\t" + dto1.getPassword());

		// session.evict(dto1); // evict method used to clear obj first level cache

		System.out.println("---------------------------------");

		UserDTO dto2 = (UserDTO) session.get(UserDTO.class, 1);

		System.out.print(dto2.getId());
		System.out.print("\t" + dto2.getFirstName());
		System.out.print("\t" + dto2.getLastName());
		System.out.print("\t" + dto2.getLogin());
		System.out.print("\t" + dto2.getPassword());

		session.close();
	}

}
