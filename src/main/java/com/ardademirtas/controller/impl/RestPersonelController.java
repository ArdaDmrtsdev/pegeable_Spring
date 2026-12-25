package com.ardademirtas.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ardademirtas.controller.IRestPersonelController;
import com.ardademirtas.dto.DtoPersonel;
import com.ardademirtas.entitiy.Personel;
import com.ardademirtas.service.IPersonelService;
import com.ardademirtas.utils.RestPageableEntity;
import com.ardademirtas.utils.RestPageableRequest;
import com.ardademirtas.utils.RestRootEntity;

@RestController
@RequestMapping("/rest/api/personel")
public class RestPersonelController extends RestBaseController implements IRestPersonelController {

	@Autowired
	private IPersonelService personelService;

	@GetMapping("/list/pageable")
	@Override
	public RestRootEntity<RestPageableEntity<DtoPersonel>>findAllPageable(@ModelAttribute RestPageableRequest pageable) {

		Pageable returnPageable = toPageable(pageable);

		 Page<Personel> Page = personelService.findAllPageable(returnPageable);

		 RestPageableEntity<DtoPersonel> pageableResponse = toPageableResponse(Page, personelService.toDtoList(Page.getContent()));
		
		 return ok(pageableResponse);
	}

}
