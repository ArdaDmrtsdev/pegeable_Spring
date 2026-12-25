package com.ardademirtas.controller;

import com.ardademirtas.dto.DtoPersonel;
import com.ardademirtas.utils.RestPageableEntity;
import com.ardademirtas.utils.RestPageableRequest;
import com.ardademirtas.utils.RestRootEntity;

public interface IRestPersonelController {

	
	public RestRootEntity<RestPageableEntity<DtoPersonel>> findAllPageable(RestPageableRequest pageableRequest);
}
