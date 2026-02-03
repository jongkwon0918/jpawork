package com.bs.jpa.model.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.bs.jpa.common.Gender;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity(name="member_entity")

//테이블에 관련된 내용을 설정
@Table(name="MEMBER_ENTITY_JK", 
		uniqueConstraints = @UniqueConstraint(name="uq_id_phone", columnNames = {"MEMBER_ID","MEMBER_PHONE"}))
//		,indexes = {@Index(name="idx_memberid0918", columnList = "MEMBER_ID,MEMBERNAME")}
//)

//sequence 객체 생성하기
@SequenceGenerator(
		name="seqMemberNo", 
		sequenceName="seq_member_no", 
		initialValue=1, 
		allocationSize=1
		)
public class MemberEntity {
	@Id
	@GeneratedValue(generator = "seqMemberNo", strategy = GenerationType.SEQUENCE)
	@Column(name = "MEMBER_NO")
	private Long memberNo; 
	
	@Column(name = "MEMBER_ID", nullable = false, unique = true)
	private String memberId;
	
	@Column(name = "MEMBER_PWD", length = 50)
	private String password;
	
	private String memberName;
	
	@Column(name = "MEMBER_GENDER")
	@Enumerated(EnumType.STRING)
	private Gender gender; 
	
	@Column(name = "MEMBER_PHONE", columnDefinition = "varchar2(20) default '없음' NOT NULL UNIQUE")
	private String phone;
	
	@Temporal(TemporalType.DATE)
	private LocalDate birthDay;
	
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime accessTime;
	
	@Embedded
	private Address address;
	
	@Transient
	private int count;
}













