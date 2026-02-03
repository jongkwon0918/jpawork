package com.bs.spring.controller;

import java.net.ContentHandler;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bs.spring.model.dto.MemberDTO;
import com.bs.spring.model.service.MemberService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
//@Controller
//@ResponseBody
@RequestMapping("/jpa/member")
public class JpaTestController {
	@Autowired
	private final MemberService service;
	
	@GetMapping("/{id}")
	public MemberDTO getMember(@PathVariable String id) {
		return service.getMemberById(id);
	}
	
	@GetMapping
	public List<MemberDTO> getMembers() {
		return service.getMembers();
	}
	
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)//JSON으로 온게 아니면 차단
	public boolean saveMember(@RequestBody MemberDTO member) {
		return service.insertMember(member);
	}
	
	@GetMapping("/member")
	public List<MemberDTO> searchMemberParam(String name, Integer age){
		return searchMemberParam(name, age);
	}
}

