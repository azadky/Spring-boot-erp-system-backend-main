package org.kilicmarble.erp.services.mapper;

import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.dto.request.CompanyDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper(componentModel = "spring")
public interface CompanyMapper extends EntityMapper<CompanyDTO, Company> {
    CompanyDTO toDto(Company s);
    List<CompanyDTO> toDto(List<Company> s);
}