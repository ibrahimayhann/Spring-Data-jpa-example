package com.ibrahimayhan.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(value = Include.NON_NULL)//bunun amacı herhangi bir değişken null olursa onu dönmemek,yani sadece null olmayanların dönmesini sağlıyor
									// iki yönlü onetoone ilişkisi yaptığımız için buradaki customer nesnesinin içindeki adres değişkeni null olduğu için  customer nesnesinin içindeki değişkenlerden adresi dönmemeye yarıyor

public class DtoAddress {

	private Long id;
	
	private String description;
	
	private DtoCustomer customer;
}
