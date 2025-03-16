package org.kilicmarble.erp.services;


import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.dto.request.CompanyDTO;
import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.kilicmarble.erp.repository.CompanyRepository;
import org.kilicmarble.erp.services.mapper.CompanyMapper;
import org.kilicmarble.erp.utils.FileSaver;
import org.kilicmarble.erp.utils.FileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;
    private final FileSaver fileSaver;
    private final FileSystem fileSystem;
    private final Logger LOGGER = LoggerFactory.getLogger(CompanyService.class);

    public CompanyService(CompanyRepository companyRepository, CompanyMapper companyMapper, FileSaver fileSaver, FileSystem fileSystem) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
        this.fileSaver = fileSaver;
        this.fileSystem = fileSystem;
    }

    @Transactional(readOnly = true)
    public List<CompanyDTO> getAll() {
        List<Company> companies = companyRepository.findAll();
        return companyMapper.toDto(companies);
    }


    @Transactional(readOnly = true)
    public Page<CompanyDTO> getAll(Pageable pageable, String search) {
        Page<Company> companies = companyRepository.getAllPaginate(search, pageable);

        return companies.map(companyMapper::toDto);
    }

    @Transactional(readOnly = true)
    public CompanyDTO getById(Long id) {
        return companyRepository.findById(id)
                .map(companyMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Company not found"));
    }

    public Optional<Company> getEntityById(Long id) {
        return companyRepository.findById(id);
    }

    @Transactional
    public CompanyDTO create(CompanyDTO dto) {
        companyRepository.findByCompanyName(dto.getCompanyName())
                .ifPresent(company -> {
                    throw new RuntimeException(dto.getCompanyName()+" ismi ile kayıtlı şirket var.");
                });
        companyRepository.findByTaxNumber(dto.getTaxNumber())
                .ifPresent(company -> {
                    throw new RuntimeException(dto.getTaxNumber() + " vergi numarası ile kayıtlı şirket var.");
                });
        Company company = companyMapper.toEntity(dto);
        company = companyRepository.save(company);
        return companyMapper.toDto(company);
    }

    @Transactional
    public CompanyDTO update(CompanyDTO dto, Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Company not found with id %d", id)));
        company.setCompanyName(dto.getCompanyName());
        company.setTaxNumber(dto.getTaxNumber());
        company.setAddress(dto.getAddress());
        company.setPhoneNumber(dto.getPhoneNumber());
        company.setEmail(dto.getEmail());
        company.setLogo(dto.getLogo());
        company.setActive(dto.getActive());
        company = companyRepository.save(company);

        return companyMapper.toDto(company);
    }


    @Transactional
    public void deleteById(Long id) {
        companyRepository.deleteById(id);
    }

    public void updateLogo(Long companyId, MultipartFile logo){
        Company company = companyRepository.findById(companyId)
                            .orElseThrow(() -> new RuntimeException("Company not found with id " + companyId));
        try {
            fileSystem.deleteFile(UploadDirectoryType.IMAGE, company.getLogo());
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }
        try {
            String fileName  = fileSaver.saveFile(logo);

            company.setLogo(fileName);
            companyRepository.save(company);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
