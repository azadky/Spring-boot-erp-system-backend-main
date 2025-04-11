package org.kilicmarble.erp.services;

import jakarta.persistence.EntityNotFoundException;
import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.domain.company.CompanyContact;
import org.kilicmarble.erp.dto.request.CompanyContactDTO;
import org.kilicmarble.erp.repository.CompanyContactRepository;
import org.kilicmarble.erp.services.mapper.CompanyContactMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    public CompanyContactDTO create(CompanyContactDTO dto, Long companyId) {
        Company company = companyService.getEntityById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found with id " + companyId));
       CompanyContact entity = companyContactMapper.toEntity(dto);
       entity.setCompany(company);
       entity.setIsDefault(false);
       CompanyContact saved = companyContactRepository.save(entity);
       return companyContactMapper.toDto(saved);
    }

    @Transactional
    public CompanyContactDTO update(CompanyContactDTO dto) {
        if(dto.getId() == null) {
            return null;
        }

        CompanyContact entity = companyContactMapper.toEntity(dto);

        CompanyContact saved = companyContactRepository.save(entity);
        return companyContactMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public Page<CompanyContactDTO> getAllPaginated(
            Pageable pageable,
            String search,
            Long companyId
    ) {
        Company company = companyService.getEntityById(companyId)
                .orElseThrow(() -> new EntityNotFoundException("Company not found with id " + companyId));

        Page<CompanyContactDTO> dtos = companyContactRepository
                .getByCompany(search, company, pageable)
                .map(companyContactMapper::toDto);
        return dtos;
    }


    @Transactional(readOnly = true)
    public CompanyContact getEntityById(Long contactId) {
        return companyContactRepository.findById(contactId)
                .orElseThrow(() -> new EntityNotFoundException("Contact not found with id " + contactId));
    }

    @Transactional(readOnly = true)
    public CompanyContactDTO getDtoById(Long contactId) {
        return companyContactRepository.findById(contactId)
                .map(companyContactMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Contact not found with id " + contactId));
    }

    @Transactional
    public void setDefaultContact(Long companyId, Long contactId) {
        Company company = companyService.getEntityById(companyId)
                        .orElseThrow(() -> new EntityNotFoundException("Company not found with id " + companyId));
        companyContactRepository.findById(contactId)
                        .orElseThrow(() -> new EntityNotFoundException("Contact not found with id " + contactId));

        companyContactRepository.clearDefaultContact(company);
        companyContactRepository.setDefaultContact(contactId);
    }


    public void delete(Long companyId, Long contactId) {
        companyService.getEntityById(companyId)
                .orElseThrow(() -> new EntityNotFoundException("Company not found with id " + companyId));
        CompanyContact companyContact = companyContactRepository.findByCompanyIdAndId(companyId, contactId)
                .orElseThrow(() -> new EntityNotFoundException("Contact not found with id " + contactId));
        companyContactRepository.delete(companyContact);
    }
}
