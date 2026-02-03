package com.bs.jpa.model.entity.compose;

import java.io.Serializable;

//복합키로 설정한 값을 연결해주는 객체
//조건
// 1. public클래스
// 2. 기본생성자가 있어야함
// 3. Serializeable인터페이스를 구현
// 4. equals, hasCode 오버라이딩 되어 있어야함
public class ComposeKeyMapping implements Serializable{
	private static final long serialVersionUID = -1483461426119704963L;
	
	private Long firstId;
	private Long secondId;
	
}
