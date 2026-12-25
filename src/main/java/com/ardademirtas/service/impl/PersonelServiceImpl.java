package com.ardademirtas.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ardademirtas.dto.DtoDepartment;
import com.ardademirtas.dto.DtoPersonel;
import com.ardademirtas.entitiy.Department;
import com.ardademirtas.entitiy.Personel;
import com.ardademirtas.repository.PersonelRepository;
import com.ardademirtas.service.IPersonelService;

@Service
public class PersonelServiceImpl implements IPersonelService {

	@Autowired
	private PersonelRepository personelRepository;

	@Override
	public Page<Personel> findAllPageable(Pageable pageable) {

		Page<Personel> page = personelRepository.findAll(pageable);

		if (page.isEmpty()) {
			return null;
		}

		return page;
	}

	@Override
	public List<DtoPersonel> toDtoList(List<Personel> personelList) {

		List<DtoPersonel> dtoPersonels = new ArrayList<>();

		for (Personel personel : personelList) {

			DtoPersonel dtoPersonel = new DtoPersonel();

			BeanUtils.copyProperties(personel, dtoPersonel);

			Department department = personel.getDepartment();

			DtoDepartment dtoDepartment = new DtoDepartment();
			BeanUtils.copyProperties(department, dtoDepartment);

			dtoPersonel.setDtoDepartment(dtoDepartment);

			dtoPersonels.add(dtoPersonel);

		}

		return dtoPersonels;
	}

}
