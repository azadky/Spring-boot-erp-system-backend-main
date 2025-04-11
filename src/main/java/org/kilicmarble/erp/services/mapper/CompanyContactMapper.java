package org.kilicmarble.erp.services.mapper;

import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.domain.company.CompanyContact;
import org.kilicmarble.erp.dto.request.CompanyContactDTO;
import org.kilicmarble.erp.repository.CompanyRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class CompanyContactMapper implements EntityMapper<CompanyContactDTO, CompanyContact> {

    @Autowired
    private CompanyRepository companyRepository;

    @Mapping(source = "companyId", target = "company", qualifiedByName = "idToCompany")
    @Mapping(target = "isDefault", expression = "java(dto.getIsDefault() ? dto.getIsDefault() : false)")
    public abstract CompanyContact toEntity(CompanyContactDTO dto);


    @Mapping(source = "company", target = "companyId", qualifiedByName = "companyToID")
    @Mapping(source = "company", target = "companyName", qualifiedByName = "companyToString")
    public abstract CompanyContactDTO toDto(CompanyContact entity);

    @Named("idToCompany")
    Company idToCompany(Long id) {
        if(id == null) {
            return null;
        }
        return companyRepository.findById(id).orElse(null);
    }

    @Named("companyToID")
    Long companyToID(Company company) {
        return company != null ? company.getId() : null;
    }

    @Named("companyToString")
    String companyToString(Company company) {
        return company != null ? company.getCompanyName() : null;
    }

}
