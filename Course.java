package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="course")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long courseId;
	
	@NotBlank(message = "Course name is Required")
	private String courseName;
	
	@NotBlank(message = "Duration Is Required")
	private String duration;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="trainer_Id")
	private Trainer trainer;
	@OneToMany(mappedBy = "course",
			cascade = CascadeType.ALL,
			fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Enrollment> enrollment;
	@CreationTimestamp
	private LocalDateTime createDate;
	
	@UpdateTimestamp
	private LocalDateTime updateDate;

	@Version
	private Long version;

}
