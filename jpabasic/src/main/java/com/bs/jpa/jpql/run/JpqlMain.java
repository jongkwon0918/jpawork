package com.bs.jpa.jpql.run;

import com.bs.jpa.common.JPATemplate;
import com.bs.jpql.controller.CriteriaController;
import com.bs.jpql.controller.JPQLController;
import com.bs.jpql.controller.QueryDSLController;

import jakarta.persistence.EntityManager;

public class JpqlMain {
	public static void main(String[] args) {
		EntityManager em=JPATemplate.getWebEntityManagerFactory().createEntityManager();
		
//		new JPQLController().basicJPQLTest(em);
//		new JPQLController().jpqlWhereTest(em);
//		new JPQLController().groupFunction(em);
//		new JPQLController().basicJoin(em);
		
//		new CriteriaController().basicCriteria(em);
//		new CriteriaController().searchkeyword(em);
		
		new QueryDSLController().basicQueryDsl(em);
	}
}
