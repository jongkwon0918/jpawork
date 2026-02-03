package com.bs.jpa.model.entity.manytomany;

import java.util.List;

import com.bs.jpa.common.Gender;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "STUDENT_JK")
@SequenceGenerator(name = "seqStudentNo", sequenceName = "seq_student_no_js", allocationSize = 1, initialValue = 1)
public class Student2Entity {
	@Id
	@GeneratedValue(generator = "seqStudentNo", strategy = GenerationType.SEQUENCE)
	private Long studentNo;
	
	private String name;
	private Integer grade;
	private Integer classroom;
	private Gender gender;
	
	 @ManyToMany(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
	 @JoinTable( name = "student_subject_jk", joinColumns = @JoinColumn(name="student_ref"), inverseJoinColumns
	  = @JoinColumn(name="subject_ref"))
	 private List<SubjectEntity> subjects;
}
