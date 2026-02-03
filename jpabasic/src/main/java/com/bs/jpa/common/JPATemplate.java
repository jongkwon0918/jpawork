package com.bs.jpa.common;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPATemplate {
	private static EntityManagerFactory factory;
	private static EntityManagerFactory webfactory;
	public static EntityManagerFactory getWebEntityManagerFactory() {
		if (webfactory==null) {
			webfactory=Persistence.createEntityManagerFactory("webdb");
		}
		return webfactory;
	}
	public static EntityManagerFactory getEntityManagerFactory() {
		if (factory==null) {
			factory=Persistence.createEntityManagerFactory("basicjpa");
		}
		return factory;
	}
}
