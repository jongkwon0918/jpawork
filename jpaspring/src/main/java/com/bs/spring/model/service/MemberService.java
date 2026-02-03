package com.bs.spring.model.service;

import java.util.List;

import com.bs.spring.model.dto.MemberDTO;

public interface MemberService {
	MemberDTO getMemberById(String userId);
	List<MemberDTO> getMembers();
	boolean insertMember(MemberDTO member);
	List<MemberDTO> getMemberByNameAndAge(String name,Integer age);
}
