package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.company.CompanyContact;
import org.kilicmarble.erp.dto.request.CompanyContactDTO;
import org.kilicmarble.erp.repository.CompanyContactRepository;
import org.kilicmarble.erp.services.mapper.CompanyContactMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompanyContactService {

    private final CompanyContactRepository companyContactRepository;
    private final CompanyContactMapper companyContactMapper;
    private final CompanyService companyService;

    public CompanyContactService(CompanyContactRepository companyContactRepository, CompanyContactMapper companyContactMapper, CompanyService companyService) {
        this.companyContactRepository = companyContactRepository;
        this.companyContactMapper = companyContactMapper;
        this.companyService = companyService;
    }

    @Transactional
    public CompanyContactDTO create(CompanyContactDTO dto) {
       CompanyContact entity = companyContactMapper.toEntity(dto);
       CompanyContact saved = companyContactRepository.save(entity);
       return companyContactMapper.toDto(saved);
    }

    public CompanyContactDTO update(CompanyContactDTO dto) {
        if(dto.getId() == null) {
            return null;
        }


        CompanyContact entity = companyContactMapper.toEntity(dto);
        CompanyContact saved = companyContactRepository.save(entity);
        return companyContactMapper.toDto(saved);
    }
}
