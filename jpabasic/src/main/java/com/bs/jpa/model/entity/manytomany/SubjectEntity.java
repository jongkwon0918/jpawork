package com.bs.jpa.model.entity.manytomany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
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
@Table(name = "SUBJECT_JK")
@SequenceGenerator(name = "seqSubjectNo", sequenceName = "seq_subject_no_js", allocationSize = 1, initialValue = 1)
public class SubjectEntity {
	@Id
	@GeneratedValue(generator = "seqSubjectNo", strategy = GenerationType.SEQUENCE)
	private Long subjectNo;
	
	private String subName;
	private Integer subPrice;
	
	@ToString.Exclude
	@ManyToMany(mappedBy = "subjects")
	private List<Student2Entity> students=new ArrayList<>();
}
