package com.bs.jpql.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Arrays;

import com.bs.jpa.jpql.model.entity.BoardEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class CriteriaController {
	//JPA에서 공식적으로 제공하는 메소드로 JPQL구문을 작성하는 기능
	public void basicCriteria(EntityManager em) {
		//1. criteria빌더를 생성
		CriteriaBuilder cb= em.getCriteriaBuilder();
		
		//2. 쿼리문 실행 후 반환객체를 설정
		CriteriaQuery<BoardEntity> criteriaQuery=cb.createQuery(BoardEntity.class);
		
		//SELECT B FROM BoardEntity b;
		//3. from절 설정하기
		Root<BoardEntity> board =criteriaQuery.from(BoardEntity.class);
		
		//4. select절 설정
		criteriaQuery.select(board);
		
		//쿼리실핼
		TypedQuery<BoardEntity> tquery=em.createQuery(criteriaQuery);
		tquery.getResultStream().forEach(System.out::println);
		
		
		
		//단일 컬럼 조회
		CriteriaQuery criteriaQuery2=cb.createQuery(Object.class);
		//FROM절
		Root<BoardEntity> boards=criteriaQuery2.from(BoardEntity.class);
		//select
		criteriaQuery2.select(boards.get("boardContent"));
		em.createQuery(criteriaQuery2).getResultStream().forEach(System.out::println);
		
		
		
		
		
		//다수컬럼 지정하기
		//select문 multiselect()를 이용
		CriteriaQuery criteriaQuery3=cb.createQuery(Object[].class);
		Root<BoardEntity> multibBoards = criteriaQuery3.from(BoardEntity.class);
		criteriaQuery3.multiselect(multibBoards.get("boardTitle"),multibBoards.get("boardReadCount"));
		em.createQuery(criteriaQuery3).getResultList()
		.forEach(e->{
					Arrays.stream((Object[])e).forEach(System.out::println);
				});
		
		
		
		criteriaQuery3.select(
				cb.array(multibBoards.get("boardTitle"),
						multibBoards.get("boardReadCount"),
						multibBoards.get("boardDate")));
		em.createQuery(criteriaQuery3).getResultList()
		.forEach(e->{
					Arrays.stream((Object[])e).forEach(System.out::println);
				});
	}
	
	public void searchkeyword(EntityManager em) {
		//where메소드를 이용
		//where
		// 연산자-> 메소드로 만들어져있음
		// 숫자비교 -> greaterThan(), lessThan(), greaterThanOrEqualsTo() 
		//gt(), lt(), ge(), le()
		// 동등비교 -> equal(), like(), in()
		// 논리비교 -> and(), or()
		//Predicate객체로 저장
		CriteriaBuilder cb=em.getCriteriaBuilder();
		CriteriaQuery<BoardEntity> criteriaQuery=cb.createQuery(BoardEntity.class);
		Root<BoardEntity> board=criteriaQuery.from(BoardEntity.class);
		
		//where절 생성하기
		String name="user";
		Predicate boardWriter=cb.equal(board.get("boardWriter").get("userId"),name);
		
		criteriaQuery.select(board).where(boardWriter);
		
		em.createQuery(criteriaQuery).getResultList().forEach(System.out::println);
		
		
		//where절 만들기
		Predicate where = cb.greaterThan(board.get("boardDate"), Date.valueOf(LocalDate.of(2018, 04, 01)));
		
		Predicate where2= cb.like(board.get("boardWriter").get("userName"), cb.parameter(String.class, "name"));
		
		Predicate and=cb.and(where, where2);
		criteriaQuery.select(board).where(and);
		Query query=em.createQuery(criteriaQuery);
		query.setParameter("name", '%'+name+'%');
		query.getResultList().forEach(System.out::println);
	}
	
	
}














