package com.bs.spring.model.dto;

import java.sql.Date;

import com.bs.spring.model.entity.MemberEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class MemberDTO {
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
	
	public MemberEntity convert() {
		return MemberEntity.builder()
				.userId(userId)
				.password(password)
				.userId(userId)
				.gender(gender)
				.age(age)
				.phone(phone)
				.email(email)
				.address(address)
				.hobby(hobby)
				.enrollDate(enrollDate)
				.build();
	}
}
