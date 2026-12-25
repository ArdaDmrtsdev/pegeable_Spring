package com.ardademirtas.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ardademirtas.dto.DtoPersonel;
import com.ardademirtas.entitiy.Personel;

public interface IPersonelService {

	Page<Personel> findAllPageable(Pageable pageable);
	
	List<DtoPersonel> toDtoList(List<Personel>personelList);
	
}
