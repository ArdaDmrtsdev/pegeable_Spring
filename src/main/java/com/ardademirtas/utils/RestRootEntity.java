package com.ardademirtas.utils;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestRootEntity<T> {

	private Integer status;

	private T payload;



	public static <T> RestRootEntity<T> ok(T payload) {

		RestRootEntity<T> rootEntity = new RestRootEntity<>();
		rootEntity.setStatus(HttpStatus.OK.value());
		rootEntity.setPayload(payload);

		return rootEntity;

	}

}
