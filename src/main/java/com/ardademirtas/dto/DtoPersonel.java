package com.ardademirtas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoPersonel {
	
	
	
	 private String firstname;
	 
	 private String lastname;
	 
	 private DtoDepartment  dtoDepartment;

}
