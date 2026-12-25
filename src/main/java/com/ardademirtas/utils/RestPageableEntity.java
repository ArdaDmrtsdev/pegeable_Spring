package com.ardademirtas.utils;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestPageableEntity<T> {

	private List<T> contetent;

	private int pageNumber;

	private int pageSize;
	
    private long totalElement;
    
    
    
  // we have a design an custom response class.
	

}
