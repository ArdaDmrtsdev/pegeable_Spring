package com.ardademirtas.utils;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import lombok.experimental.UtilityClass;

@UtilityClass    // bu classdan artık bır nesne turetılemez bütün metotlar statıc olur
				 // otomatıkmen arka planda.
public class PagerUtils {

	public boolean isNullOrEmpty(String value) {

		return value == null || value.trim().length() == 0;
	}

	public Pageable toPageable(RestPageableRequest request) {

		if (!isNullOrEmpty(request.getColumnName())) {

			Sort sort =  request.isAsc() ? Sort.by(Direction.ASC, request.getColumnName())
					: Sort.by(Direction.DESC, request.getColumnName());

			return PageRequest.of(request.getPageNumber(), request.getPageSize(), sort);
		}

		return PageRequest.of(request.getPageNumber(), request.getPageSize());
	}

	public <T> RestPageableEntity<T> toPageableResponse(Page<?> page, List<T> content) {

		RestPageableEntity<T> restPageableEntity = new RestPageableEntity<>();
		restPageableEntity.setContetent(content);
		restPageableEntity.setPageNumber(page.getPageable().getPageNumber());
		restPageableEntity.setPageSize(page.getPageable().getPageSize());
		restPageableEntity.setTotalElement(page.getTotalElements());

		return restPageableEntity;

	}

}
