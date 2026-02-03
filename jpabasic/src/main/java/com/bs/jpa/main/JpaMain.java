package com.bs.jpa.main;

import com.bs.jpa.common.JPATemplate;
import com.bs.jpa.controller.AssociationController;
import com.bs.jpa.controller.BasicController;
import com.bs.jpa.controller.WebController;
import com.bs.jpa.model.entity.WebMemberEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class JpaMain {
	public static void main(String[] args) {
		EntityManagerFactory factory = JPATemplate.getEntityManagerFactory();
		
		// 영속성 컨텍스트를 관리하는 EntityManager클래스를 생성 
		EntityManager em=factory.createEntityManager();
		
		//트랜잭션을 관리하는 EntityTransaction클래스를 생성	
		EntityTransaction et=em.getTransaction();
		
		BasicController bc=new BasicController();
//		bc.basicEntityUse(em);
//		bc.basicTest2(em);
//		bc.basicTest3(em);
		
//		bc.selectTest(em);
		
		AssociationController ac=new AssociationController();
//		ac.oneToManyTest(em);
//		ac.oneToManyTest2(em);
//		ac.insertTest(em);
//		ac.removeStudent(em, 12L);
//		ac.removeLesson(em, 2L);
//		ac.searchData(em);
//		ac.manyToManyTest(em);
//		ac.manyToManySearch(em);
//		ac.manyToManyTest(em);
//		ac.manyToManyTest2(em);
		
		WebController wc=new WebController();
		EntityManager webem=JPATemplate.getWebEntityManagerFactory().createEntityManager();
		wc.searchMember(em, "admin");
		WebMemberEntity m = WebMemberEntity.builder()
				.userId("jkpark_02")
				.password("1234")
				.userName("jkp")
				.age(26)
				.gender("M")
				.email("test@test")
				.phone("0103446698")
				.address("경남 창원")
				.hobby("운동, 코딩, 독서")
				.build();
		wc.insertMember(webem, m);
		wc.updateMember(webem, "jkpark_01", 60);
		wc.searchMemberAll(webem);
	}
}
