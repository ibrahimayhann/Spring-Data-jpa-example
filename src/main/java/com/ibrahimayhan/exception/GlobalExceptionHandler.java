package com.ibrahimayhan.exception;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice 
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handlehandleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
		
		Map<String, List<String>> errorsMap=new HashMap<>();
		
		for (ObjectError objectError : ex.getBindingResult().getAllErrors()) {
			
			if(objectError instanceof FieldError fieldError) {
				
				String fieldName=fieldError.getField();
				String errorMessage=fieldError.getDefaultMessage();
				
				errorsMap.computeIfAbsent(fieldName, k->new ArrayList<>()).add(errorMessage);
				
			}else {
				String errorMessage=objectError.getDefaultMessage();
				errorsMap.computeIfAbsent("Global",k->new ArrayList<>()).add(errorMessage);
			}
			
		}
		
		
		return ResponseEntity.badRequest().body(createApiError(errorsMap));
	}
	private <T>ApiError<T> createApiError(T errors){
		
		ApiError<T> apiError=new ApiError<>();
		 apiError.setId(UUID.randomUUID().toString());
		 apiError.setErrorTime(new Date());
		 apiError.setErrors(errors);
		 return apiError;
	}
	
	
	
	
}
//eski kodlar
/*package com.ibrahimayhan.exception;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice //hata yönetmek için bu anotasyonu eklemek lazım
// → Bu sınıfı global bir exception handler olarak tanımlar. Tüm controller'lar için geçerlidir.
public class GlobalExceptionHandler {
	
	//value olarak verdiğimiz clas loglarda çıkan bir hata türüdür bu hata her olduğunda şimdi yazdığımız metot tetiklenecektir
	//bu metoda verdiğim parametre de şudur:anotasyonun yakaladığı hatayı bu metoda parametre olarak geçiyorum
	// → @Valid validasyon hatalarında otomatik devreye giren handler metottur.
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		
		// bu hashmapte keyimiz string örn. username karşısındaki ise bir liste username de 2 farklı hata olsa bu liste o hataları tutuyor artık kaç tane ise
		// → Key: alan adı, Value: aynı alan için oluşan hata mesajları listesi.
		Map<String, List<String>> errorsMap = new HashMap<>();
		
		//for içine yazdığım kod bana hataların olduğu bir liste döndüğü için bu listeyi for ile dönüyorum
		// → Tüm validasyon hatalarını gezmek için for-each kullanıyoruz.
		for (ObjectError objError : ex.getBindingResult().getAllErrors()) {
			
			// bana dönen hata listesi içindeki her bir hata objecterror tipinde olduğu için bu tiple dönüyorum listeyi
			// → getAllErrors() hem field hatalarını hem de global nesne hatalarını dönebilir. Biz sadece FieldError'lara odaklanıyoruz.
			if (objError instanceof FieldError fieldError) {

				// → Hatanın oluştuğu alanın ismini alırız (örnek: "firstName")
				String fieldName = fieldError.getField();

				// → Hata mesajını alırız (örnek: "boş bırakılamaz", "3-12 karakter arası olmalı" vs.)
				String errorMessage = fieldError.getDefaultMessage();

				// daha önce aynı alan ismi varsa var olan listeye yeni mesajı ekliyoruz
				// → Böylece aynı alan için birden fazla hata varsa, hepsi aynı listede toplanır.
				errorsMap.computeIfAbsent(fieldName, k -> new ArrayList<>()).add(errorMessage);
			} 
			// yoksa yeni liste oluşturup içine hatayı ekliyoruz
			// → İlk defa bu alan için bir hata varsa, yeni liste başlatılır.
			else {
				String errorMessage = objError.getDefaultMessage();
				errorsMap.computeIfAbsent("global", k -> new ArrayList<>()).add(errorMessage);
			}
		}
		
		// yukarda hazırladığımız hataları json olarak döndürmek için apıerror metotuna yolluyoruz
		// → Hata yapısını ApiError formatına çevirip HTTP 400 olarak response döneriz.
		return ResponseEntity.badRequest().body(createApiError(errorsMap));
	}
	
	// → Hata yanıtını belirli formatta döndürmek için kullanılan yardımcı metot
	private <T> ApiError<T> createApiError(T errors) {
		ApiError<T> apiError = new ApiError<>();
		apiError.setId(UUID.randomUUID().toString()); // benzersiz hata id'si oluşturur
		// → Bu ID ile loglarda bu hatayı izlemek kolay olur.
		apiError.setErrorTime(new Date()); // hata oluşma zamanı
		apiError.setErrors(errors); // hata detaylarını set ettik
		return apiError;
	}
}*/

