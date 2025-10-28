package com.ibrahimayhan.dto;

import java.time.LocalDate;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoStudentIU {

	@NotEmpty(message = "firstname boş bırakılamaz!") //bu anatosyanlo hem emty hem nulları yakalayabilirz//jakarta olanı seçeceğiz pomxml dosyasında validation dependecy sini eklemiştik
	//@Min(value = 3,message = "en az 3  olmalı")
	//@Max(value = 12,message = "en fazla 12 olmalı") min ve max sayısal değerler için kullanılır
	
	@Size(min = 3,max = 12)//size string uzunluk için kullanılır
	private String firstName;
	
	@Size(min = 3,max = 12)
	private String lastName;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthofDate;
	
	//bir de email anotasyonu var lazım olursa kullanırız

}
