package com.bs.spring.model.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bs.spring.model.dto.MemberDTO;
import com.bs.spring.model.entity.MemberEntity;
import com.bs.spring.model.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MemberServiceImpl implements MemberService {
	private final MemberRepository repository;
	@Override
	public MemberDTO getMemberById(String userId) {
		
		return repository.findById(userId).orElse(new MemberEntity()).convert();
	}

	@Override
	public List<MemberDTO> getMembers() {
		
		return repository.findAll().stream().map(MemberEntity::convert).toList();
	}

	@Override
	public boolean insertMember(MemberDTO member) {
		
		try {
			repository.save(member.convert());
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	@Override
	public List<MemberDTO> getMemberByNameAndAge(String name, Integer age) {
		
		return repository
				.findMemberEntityByUserNameLikeAndAgeGreaterThan(name, age)
				.stream()
				.map(MemberEntity::convert)
				.toList();
	}

}
