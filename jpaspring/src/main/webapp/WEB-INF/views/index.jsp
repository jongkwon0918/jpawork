<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JPA테스트</title>
</head>
<body>
	<h2>JPA테스트 페이지</h2>
	<div>
		<input id="userId"><button onclick="searchId();">아이디조회</button>
		<div id="content">
		</div>
		<button onclick="searchAll();">전체조회</button>
	</div>
	<script>
		const searchAll=async ()=>{
			const response=await fetch("/spring/jpa/member");
			if (response.ok) {
				const data=await response.json();
				console.log(data);
			}
		}
		const searchId=async ()=>{
			const id=userId.value;
			const response=await fetch("/spring/jpa/member/"+id);
			if(response.ok){
				const data=await response.json();
				console.log(data);
				const $ul=Object.values(data).reduce((pre,d)=>{
					const $li = document.createElement("li");
					$li.innerText = d;
					pre.appendChild($li);
					return pre;
				}, document.createElement("ul"));
				
				document.getElementById("content").appendChild($ul);
			}
		}
	</script>
</body>
</html>