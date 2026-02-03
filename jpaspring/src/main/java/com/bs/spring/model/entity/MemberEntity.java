package com.bs.spring.model.entity;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.bs.spring.model.dto.MemberDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "MEMBER")
public class MemberEntity {
	@Id
	private String userId;
	
	private String password;
	private String userName;
	private String gender;
	private Integer age;
	private String phone;
	private String email;
	private String address;
	private String hobby;
	private Date enrollDate;

	
	public MemberDTO convert() {
		return MemberDTO.builder()
				.userId(userId)
				.password(password)
				.userId(userId)
				.gender(gender)
				.age(age)
				.phone(phone)
				.email(email)
				.address(address)
				.hobby(hobby)
				.enrollDate(new java.sql.Date(enrollDate.getTime()))
				.build();
	}
}
