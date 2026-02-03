package com.bs.spring.model.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bs.spring.model.entity.MemberEntity;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, String>{
	List<MemberEntity> findMemberEntityByUserNameLikeAndAgeGreaterThan(String name, Integer age);
	
	@Query("SELECT m from MemberEntity m where m.age>=:age")
	List<MemberEntity> findMemberTest(@Param(value = "age") Integer age);
	
//	@Query(nativeQuery = "") -> 권장 안함
}
