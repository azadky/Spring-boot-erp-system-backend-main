package org.kilicmarble.erp.services.mapper;

import org.kilicmarble.erp.domain.Country;
import org.kilicmarble.erp.dto.request.CountryDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper extends EntityMapper<CountryDTO, Country>{
}
