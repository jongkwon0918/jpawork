package com.bs.jpql.controller;

import java.util.Arrays;
import java.util.List;

import com.bs.jpa.jpql.model.entity.BoardEntity;
import com.bs.jpa.model.entity.WebMemberEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class JPQLController {
	public void basicJPQLTest(EntityManager em) {
		//JPQL이용하기
		//1. SELECT문 이용하기
		//	1.1) SELECT문의 대소문자를 구분함 -> 예약어는 예외(SELECT, FROM, AS)
		//	1.2) 설정한 엔티티명으로 조회(테이블명 아님!!)
		//		@Entity(name="엔티티명")/ 설정안하면 클래스명이 Entity명이 됨
		//	1.3) from뒤에 엔티티명을 작성하고 반드시 별칭을 부여
		BoardEntity b= em.find(BoardEntity.class, 2);
		
		String sql="SELECT b from BoardEntity b";
		//createQuery()메소드를 이용해서 쿼리실행객체를 생성
		//Query/TypeQuery 두객체로 반환
		//Query : 타입이 정해지지않았을때 사용하는 객체
		//TypeQuery : 타입을 설정했을때 사용하는 객체
		Query query=em.createQuery(sql);
		TypedQuery<BoardEntity> tquery=em.createQuery(sql,BoardEntity.class);
		
//		List<Object> result= query.getResultList();
//		result.forEach(System.out::println);
		
		sql="""
				select m.boardTitle, m.boardContent, m.boardDate from BoardEntity m		
			""";
		query=em.createQuery(sql);
		List<Object[]> result2=query.getResultList();
		result2.forEach(arrObj->{
			System.out.println(arrObj[0]+" "+arrObj[1]+" "+arrObj[2]);
			
		});
		
		List<BoardEntity> boards=tquery.getResultList();
		boards.forEach(board->{
			System.out.println(board.getBoardTitle()+" "+board.getBoardContent());
		});
		
		sql="select NEW com.bs.jpa.jpql.model.entity.BoardEntity(b.boardTitle, b.boardContent, b.boardDate) from BoardEntity b";
		
		tquery=em.createQuery(sql,BoardEntity.class);
		boards=tquery.getResultList();
		System.out.println(boards);
	}
	
	public void jpqlWhereTest(EntityManager em) {
		//where절 사용하기
		// SELECT 프로젝셥입력 FROM 엔티티명 별칭
		// where 별칭.필드값=값(리터값)
		String sql="""
				select m from member m where m.userId='admin'
				""";
		
		TypedQuery<WebMemberEntity> tquery=em.createQuery(sql, WebMemberEntity.class);
		tquery.getResultStream().forEach(System.out::println);
		
		//where에 변수 활용하기
		//나이 조회하기
		int age=100;
		sql="""
				SELECT m from member m where m.age >= %d
				""".formatted(age);
		tquery=em.createQuery(sql, WebMemberEntity.class);
		tquery.getResultStream().forEach(System.out::println);
		
		//변수를 파라미터로 처리하기
		//인덱값으로 설정
		sql="SELECT m from member m where m.age >= ?1";
		tquery=em.createQuery(sql,WebMemberEntity.class);
		tquery.setParameter(1, age);
		System.out.println(tquery.getResultStream().count());
		
		//key값으로 설정
		String userId="admin";
		sql="SELECT m from member m where m.userId >= :id";
		tquery=em.createQuery(sql,WebMemberEntity.class);
		tquery.setParameter("id", userId);
		System.out.println(tquery.getResultStream().count());
		
		//다수값 where절에 설정
		sql="SELECT m from member m where m.userId =:id and m.age<=:age";
		tquery=em.createQuery(sql,WebMemberEntity.class);
		tquery.setParameter("id", userId);
		tquery.setParameter("age", age);
//		System.out.println(tquery.getResultStream().count());
		//ROW가 한개일때는 getSingleResult()를 이용할 수 있음.
		System.out.println(tquery.getSingleResult().getUserId());
		
		//Like 조회
		String userName="바";
		sql="SELECT m from member m where m.userName like '%'||:name||'%'";
		tquery=em.createQuery(sql,WebMemberEntity.class);
		tquery.setParameter("name", userName);
		tquery.getResultStream().forEach(System.out::println);

	}
	
	public void groupFunction(EntityManager em) {
		//그룹함수
		// count, min, max, avg, sum
		String sql="""
				select count(m), min(m.age),max(m.age),sum(m.age),avg(m.age)
				from member m
				""";
		Query query=em.createQuery(sql);
		List<Object[]> resultArr=query.getResultList();
		resultArr.forEach(e->{
			for(Object o : e) {
				System.out.println(o);
			}
		});
		
		//groupby절 사용하기
		sql="select m.gender, count(m) from member m group by m.gender";
		query=em.createQuery(sql);
		resultArr=query.getResultList();
		resultArr.forEach(e->{
			for(Object o : e) {
				System.out.print(o+" ");
			}
			System.out.println();
		});
	}
	//1. 전체 게시글 조회
	//2. 게시글 번호가 10인 게시글 조회
	//3. 게시글 제목을 기준으로 조회하는 기능 만들기 * 부분조회하기
	//4. 게시글 조회 -> 제목, 작성자만
	//5. 최근 게시글 5개 조회
	//6. 게시글 읽은 수와 제목이 전달된 값으로 조회 읽은 수는 큰값, 제목은 부분일치
	//7. 회원별 작성한 게시글 수 조회하기
	//8. 게시글 평균 읽은 수, 최대 읽은 수, 최소 읽은 수 조회하기
	
	public void basicJoin(EntityManager em) {
		//innerjoin, outerjoin fetch join
		//join을 했을때 프로젝션으로 선택하지 않은 객체를 조회하지않는다.
		String sql="""
				select m,b
				from member m join fetch m.boards b
				""";
//		TypedQuery<WebMemberEntity> boards=em.createQuery(sql,WebMemberEntity.class);
//		boards.getResultStream().forEach(System.out::println);
		
		Query query=em.createQuery(sql);
		List<Object[]> result=query.getResultList();
		result.forEach(e->{
			Arrays.stream(e).forEach(System.out::println);
			System.out.println(e);
		});
		
		//직접 sql문 사용하기 -> 권장하지 않음
		sql="SELECT GENDER, COUNT(*) FROM MEMBER GROUP BY GENDER";
		query=em.createNativeQuery(sql);
		query.getResultStream().forEach(System.out::println);
	}
}














