package com.ibrahimayhan.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(value = Include.NON_NULL)///bunun amacı herhangi bir değişken null olursa onu dönmemek,yani sadece null olmayanların dönmesini sağlıyor
// iki yönlü onetoone ilişkisi yaptığımız için buradaki adres nesnesinin içindeki customer değişkeni null olduğu için  adres nesnesinin içindeki değişkenlerden customeri dönmemeye yarıyor

public class DtoCustomer {
	
	private Long id;
	
	private String name; 
	
	private DtoAddress address;

}
