package com.bs.jpa.model.entity.onetomany;

import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "STUDENT_JK")
@SequenceGenerator(name = "seq_studentno", sequenceName = "seq_studentno_JK", allocationSize = 1, initialValue = 1)
public class StudentEntity {
	@Id
	@GeneratedValue(generator = "seq_studentno", strategy = GenerationType.SEQUENCE)
	private Long studentNo;
	
	@Column(unique = true)
	private String studentName;
	private int studentAge;
	private String studentAddress;
	private int studentGrade;
	
	@ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
	@JoinColumn(name = "lesson_ref", nullable=false)
	private LessonEntity lesson;
	
	public void setLesson(LessonEntity lesson) {
		if(this.lesson!=null && !this.lesson.equals(lesson)) {
			this.lesson.getStudents().remove(this);
		}
		if (lesson.getStudents()==null) {
			lesson.setStudents(new ArrayList<>());
		}
		this.lesson=lesson;
		lesson.getStudents().add(this);
	}
	
	
}
