package com.bs.jpql.controller;

import java.util.List;

import com.bs.jpa.jpql.model.entity.BoardEntity;
import com.bs.jpa.jpql.model.entity.QBoardEntity;
import com.bs.jpa.model.entity.QWebMemberEntity;
import com.bs.jpa.model.entity.WebMemberEntity;
import com.querydsl.jpa.impl.JPAQuery;

import jakarta.persistence.EntityManager;

public class QueryDSLController {
	public void basicQueryDsl(EntityManager em) {
		JPAQuery<BoardEntity> query= new JPAQuery<>(em);
		//querydsl라이브러리에서 Entity를 기반으로 새로운 객체를 생성 
		QBoardEntity qboard=new QBoardEntity("board");
		
		List<BoardEntity> boards= query.from(qboard).where(qboard.boardWriter.userId.eq("admin")).fetch();
		boards.forEach(System.out::println);
	
		QWebMemberEntity member=new QWebMemberEntity("member");
		JPAQuery<WebMemberEntity> query2= new JPAQuery<>(em);
		List<WebMemberEntity> members=query2.from(member).where(member.userName.like("user")).fetch();
		members.forEach(System.out::println);
	}
}
