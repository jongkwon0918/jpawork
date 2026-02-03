package com.bs.jpa.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.bs.jpa.common.Gender;
import com.bs.jpa.model.entity.Address;
import com.bs.jpa.model.entity.BasicEntity;
import com.bs.jpa.model.entity.MemberEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

public class BasicController {
	public void basicEntityUse(EntityManager em) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		//엔티티로 선언된 클래스를 생성! -> 객체화(테이블의 1개 데이터(row))
		//비영속 상태인 객체 -> 영속상태로 변경
		BasicEntity b =new BasicEntity(); 
		b.setBasicNo(7L);
		b.setBasicName("나의 첫 entity데이터");
		b.setAccount(100);
		b.setWeight(65.2);
		System.out.println(b);
		//영속상태 만들어주기
		em.persist(b);
		
		BasicEntity b1=BasicEntity.builder()
				.basicNo(8L)
				.basicName("두번째 entity 저장")
				.account(20)
				.weight(65.5)
				.build();
		em.persist(b1);
		
		//쿼리문 실행하기
		et.commit();
		
		//조회
		//em.find()메소드를 이용
		//한개 entity객체(row)만 가져올 수 있음
		BasicEntity search=em.find(BasicEntity.class, 1L);
		System.out.println(search);
		
		search=em.find(BasicEntity.class, 8L);
		System.out.println(search);
	}
	
	public void basicTest2(EntityManager em) {
		BasicEntity be=em.getReference(BasicEntity.class, 1L);
//		BasicEntity be=em.find(BasicEntity.class, 1L);
		System.out.println(be);
		
		//영속성 컨텍스트에 등록된 객체 제거
		em.clear();
		
		BasicEntity be2 = em.find(BasicEntity.class, 1L);
		
	}
	
	public void basicTest3(EntityManager em) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		MemberEntity m=MemberEntity.builder()
				.memberId("user01")
				.password("12345")
				.memberName("종권")
				.gender(Gender.M)
				.phone("01087654321")
				.birthDay(LocalDate.of(2001, 9, 18))
				.accessTime(LocalDateTime.now())
				.address(Address.builder()
						.zipCode("59865")
						.sido("창원시")
						.gungu("성산구")
						.build())
				.build();
		em.persist(m);
		
		et.commit();
		em.clear();
		
		MemberEntity searchMember=em.find(MemberEntity.class, 22);
		System.out.println(searchMember);
	}
	
	public void insertTest(EntityManager em) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		BasicEntity bi = BasicEntity.builder()
				.basicName("권종박")
				.account(2001)
				.weight(70.2)
				.build();
		
		em.persist(bi);
		
		et.commit();
		em.clear();
		
		BasicEntity searchBasic=em.find(BasicEntity.class, 10L);
		System.out.println(searchBasic);
	}
	
	
	public void updateTest(EntityManager em, Long no) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		BasicEntity bu=em.find(BasicEntity.class, no);
		bu.setBasicName("종종권권");
//		em.flush();
		et.commit();
		
	}
	
	public void deleteTest(EntityManager em, Long no) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		BasicEntity bd=em.find(BasicEntity.class, no);
		em.remove(bd);
		et.commit();
	}
	
	public void selectTest(EntityManager em) {
		//SELECT 별칭.필드 | 별칭(== *) FROM 엔티티명 별칭 WHERE 필드명 연산자 값
		String sql = "SELECT b FROM BasicEntity b";
		Query query = em.createQuery(sql);
	
		List<BasicEntity> all= query.getResultList();
		all.forEach(System.out::println);
	}
}










