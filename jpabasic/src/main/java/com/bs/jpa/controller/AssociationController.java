package com.bs.jpa.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.bs.jpa.common.Gender;
import com.bs.jpa.common.Local;
import com.bs.jpa.model.entity.manytomany.CartEntity;
import com.bs.jpa.model.entity.manytomany.CustomerEntity;
import com.bs.jpa.model.entity.manytomany.ProductEntity;
import com.bs.jpa.model.entity.manytomany.Student2Entity;
import com.bs.jpa.model.entity.manytomany.SubjectEntity;
import com.bs.jpa.model.entity.onetomany.DepartmentEntity;
import com.bs.jpa.model.entity.onetomany.EmployeeEntity;
import com.bs.jpa.model.entity.onetomany.LessonEntity;
import com.bs.jpa.model.entity.onetomany.StudentEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class AssociationController {

	public void oneToManyTest(EntityManager em) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		
//		EmployeeEntity e= EmployeeEntity.builder()
//				.empName("종권")
//				.empAge("22")
//				.empSalary(10)
//				.empBonus(0.005)
//				.empAddress("경남 창원")
//				.build();
//		
//		DepartmentEntity d= DepartmentEntity.builder()
//				.deptName("경비실")
//				.localName(Local.ASIA)
//				.build();
//		
//		e.setDept(d);
//		
//		//영속성처리
//		em.persist(d);
//		em.persist(e);
		
		EmployeeEntity e=em.find(EmployeeEntity.class, 3L);
		DepartmentEntity d=em.find(DepartmentEntity.class, 1L);
		System.out.println(e);
		System.out.println(d);
		
		et.commit();
	}
	
	public void oneToManyTest2(EntityManager em) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		EmployeeEntity e = EmployeeEntity.builder()
				.empName("태우")
				.empAge("26")
				.empSalary(20)
				.empBonus(0.125)
				.empAddress("경남 진해")
				.build();
		
		DepartmentEntity d= em.find(DepartmentEntity.class, 1L);
		e.setDept(d);
//		d.getEmployees().add(e);
		
		em.persist(e);
		
		System.out.println(e.getDept());
		System.out.println(d.getEmployees());
		
		et.commit();
	}
	
	public void insertTest(EntityManager em) {
		em.getTransaction().begin();
		
		StudentEntity s1= StudentEntity.builder()
				.studentName("종권")
				.studentAge(12)
				.studentAddress("창원 가음정")
				.studentGrade(4)
				.build();
		
		StudentEntity s2= StudentEntity.builder()
				.studentName("태우")
				.studentAge(24)
				.studentAddress("창원 남양")
				.studentGrade(4)
				.build();
		
		StudentEntity s3= StudentEntity.builder()
				.studentName("경민")
				.studentAge(36)
				.studentAddress("창원 진해")
				.studentGrade(3)
				.build();
		
		StudentEntity s4= StudentEntity.builder()
				.studentName("호동")
				.studentAge(48)
				.studentAddress("창원 마산")
				.studentGrade(3)
				.build();
		
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		em.persist(s4);
		
		LessonEntity c1= LessonEntity.builder()
				.lessonTitle("빅데이터")
				.location("801")
				.lessonContent("빅데이터를 배움")
				.build();
		
		LessonEntity c2= LessonEntity.builder()
				.lessonTitle("자바프로그래밍")
				.location("803")
				.lessonContent("자바프로그래밍을 배움")
				.build();
		
		s1.setLesson(c1);
		s2.setLesson(c1);
		s3.setLesson(c2);
		s4.setLesson(c2);
		
		em.getTransaction().commit();
	}
	
	public void removeStudent(EntityManager em, Long studentNo) {
		em.getTransaction().begin();
		StudentEntity s=em.find(StudentEntity.class, studentNo);
		em.remove(s);
		em.getTransaction().commit();
	}
	
	public void removeLesson(EntityManager em, Long lessonNo) {
		em.getTransaction().begin();
		LessonEntity l=em.find(LessonEntity.class, lessonNo);
		em.remove(l);
		em.getTransaction().commit();
	}
	
	public void searchData(EntityManager em) {
		StudentEntity s= em.find(StudentEntity.class, 13L);
		System.out.println(s.getStudentName());
//		System.out.println(s.getLesson());
		
		LessonEntity l =em.find(LessonEntity.class, 4L);
		System.out.println(l.getLessonTitle());
		
		/*
		 * 이름으로 찾고 싶을때
		 * StudentEntity s =
		 * em.createQuery("select s from StudentEntity s where s.studentName = :name",
		 * StudentEntity.class) .setParameter("name", "종권") .getSingleResult();
		 */
		
	}
	
	public void manyTomanyTest(EntityManager em) {
		em.getTransaction().begin();
		ProductEntity p1 = ProductEntity.builder()
				.productName("RAM")
				.price(200000)
				.discount(0.2)
				.build();
		
		ProductEntity p2 = ProductEntity.builder()
				.productName("그래픽카드")
				.price(2000000)
				.discount(0.1)
				.customers(new ArrayList<>())
				.build();
		
		em.persist(p1);
		em.persist(p2);
		
		CustomerEntity c1=CustomerEntity.builder()
				.customerName("오수환")
				.age(25)
				.gender(Gender.M)
				.address("울산광역시")
				.build();
		
		CustomerEntity c2=CustomerEntity.builder()
				.customerName("김영호")
				.age(25)
				.gender(Gender.M)
				.address("경북 구미")
				.build();
		
		CustomerEntity c3=CustomerEntity.builder()
				.customerName("강원준")
				.age(25)
				.gender(Gender.M)
				.address("경남 사천")
				.build();
		
//		p1.setCustomers(List.of(c1,c2,c3));
//		p2.setCustomers(List.of(c1));
//		
		em.getTransaction().commit();
	}
	
	public void manyToManySearch(EntityManager em) {
		ProductEntity p = em.find(ProductEntity.class, 25L);
//		CustomerEntity c=p.getCustomers().get(0);
		System.out.println(p);
	}
	
	public void manyToManyTest(EntityManager em) {
		em.getTransaction().begin();
		ProductEntity p1=em.find(ProductEntity.class, 25L);
		ProductEntity p2=em.find(ProductEntity.class, 26L);
		CustomerEntity c1=em.find(CustomerEntity.class, 36L);
		CustomerEntity c2=em.find(CustomerEntity.class, 35L);
		CustomerEntity c3=em.find(CustomerEntity.class, 35L);
		
		CartEntity cart=CartEntity.builder()
				.proCount(3)
				.product(p1)
				.customer(c1)
				.proDate(LocalDate.now())
				.build();
		
		em.persist(cart);
		c1.getProducts().add(cart);
		p1.getCustomers().add(cart);
		
		em.getTransaction().commit();
	}
	
	public void manyToManyTest2(EntityManager em) {
		em.getTransaction().begin();
		Student2Entity sd1= Student2Entity.builder()
				.name("종권")
				.grade(3)
				.classroom(5)
				.gender(Gender.M)
				.build();
		
		Student2Entity sd2= Student2Entity.builder()
				.name("태우")
				.grade(4)
				.classroom(3)
				.gender(Gender.M)
				.build();
		
		SubjectEntity sj1=SubjectEntity.builder()
				.subName("파이썬프로그래밍")
				.subPrice(1200000)
				.build();
		
		SubjectEntity sj2=SubjectEntity.builder()
				.subName("JPA프로그래밍")
				.subPrice(2400000)
				.build();
		
		em.persist(sd1);
		em.persist(sd2);
		
		sd1.setSubjects(List.of(sj1,sj2));
		sd2.setSubjects(List.of(sj1));
		
		em.getTransaction().commit();
	}
}










