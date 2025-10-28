package com.ibrahimayhan.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="customer")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="name")
	private String name;
	
	@OneToOne // bu ilişkinin babası customer oldu artık postmandan customer çekince adresi de gelecek
	private Address address;//eğer adres çekince customerı da öğrenmek istiyorsak customer clasına gidip oraya da one to one 
							//eklememiz gerekir ama mapped bay kullanmak gerekir 
	
	
	
	
	
	
}
