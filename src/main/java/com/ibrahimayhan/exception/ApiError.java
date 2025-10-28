package com.ibrahimayhan.exception;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiError<T> {

	private String id;
	
	private java.util.Date errorTime;
	
	private T errors;
	
}
