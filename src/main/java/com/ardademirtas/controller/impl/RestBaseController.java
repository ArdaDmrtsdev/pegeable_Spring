package com.ardademirtas.controller.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ardademirtas.utils.PagerUtils;
import com.ardademirtas.utils.RestPageableEntity;
import com.ardademirtas.utils.RestPageableRequest;
import com.ardademirtas.utils.RestRootEntity;

public class RestBaseController {

	public Pageable toPageable(RestPageableRequest request) {

		return PagerUtils.toPageable(request);

	}

	public <T> RestPageableEntity<T> toPageableResponse(Page<?> page, List<T> content) {

		return PagerUtils.toPageableResponse(page, content);
	}

	public <T> RestRootEntity<T> ok(T payload) {

		return RestRootEntity.ok(payload);

	}

}
