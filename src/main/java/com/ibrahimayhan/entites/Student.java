package com.ibrahimayhan.entites;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="student")
@Data /*//getter ve setter ayrı ayrı yazmak yerine bunu yazınca ikisini de ayarlıyor*/
@NoArgsConstructor
@AllArgsConstructor
public class Student {

	@Id
	@Column(name = "id")//zaten default id verirdi de istersek colon adını değişebiliriz bu şekilde
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "first_name",nullable = false,length = 40)//length 40 yapınca karakter uzunluk sınırı koyuyoruz 
	private String firstName;
	
	@Column(name = "last_name",nullable = false)
	private String lastName;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Column(name = "birth_of_date",nullable = true)
	private LocalDate birthofDate;
	
	@ManyToMany
	@JoinTable(name="student_course",//yeni tablonun adını default kullanmak yerine kendimiz vermek istersek kull.
	joinColumns = @JoinColumn(name="student_id"),//ilişkinin sahibi olan entitynin ataması ve kolon adını özeelleştirmek için yazılır
	inverseJoinColumns = @JoinColumn(name="course_id"))//ilişkinin sahibi olmayan entitynin kolonunu özelleştirmek için kull.
	private List<Course>courses;//sadece manytomany bıraksak da default olarak bunu yapıyordu 
	
	
	
	
}
