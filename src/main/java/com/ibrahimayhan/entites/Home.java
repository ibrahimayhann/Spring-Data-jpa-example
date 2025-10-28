package com.ibrahimayhan.entites;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="home")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Home {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="price")
	private BigDecimal price;
	
	@OneToMany //
	private List<Room> room;
	/*room tarafından da çift taraflı oluşturmaya gerek yok sektörün yüzde 80 inde tek taraflı yapılıyor 
	 * zaten onetoone ilişkisini çift taraflı yapmıştık .(örnek olsun diye diğer 3 ilişki tek taraflı olacak)
	 * Hibernate , OneToOne de sadece entitityleri oluşuturp ilişkinin sahibi olan entitynin tablosuna ekstra kolon ekliyordu ama ilişkinin sahibi olmayan entitye herhangi bi kolon eklemiyordu 
	 * gerek olursa joini arka planda java yapıyor ama bu ilişkide yani OneToMany de ektra bir kolon değil ekstra bir tablo açıp iki entityi birleştiriyor
	 * */
	//ekstra join tablosu oluşturulur amaaaa eğer mapedby yardımıyla ilişkiyi çift yönlü yaparsak ekstra tablo oluşturmaz 
	
	
}
