package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.City;
import org.kilicmarble.erp.domain.Country;
import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.domain.company.CompanyAddress;
import org.kilicmarble.erp.dto.request.CompanyAddressDTO;
import org.kilicmarble.erp.repository.CompanyAddressRepository;
import org.kilicmarble.erp.services.mapper.CompanyAddressMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompanyAddressService {

    private final CompanyAddressRepository companyAddressRepository;
    private final CompanyService companyService;
    private final CompanyAddressMapper companyAddressMapper;
    private final CityService cityService;

    public CompanyAddressService(CompanyAddressRepository companyAddressRepository, CompanyService companyService, CompanyAddressMapper companyAddressMapper, CityService cityService) {
        this.companyAddressRepository = companyAddressRepository;
        this.companyService = companyService;
        this.companyAddressMapper = companyAddressMapper;
        this.cityService = cityService;
    }

    public Page<CompanyAddressDTO> getCompanyAddresses(Pageable pageable, String search, Long companyId) {
        Company company = companyService.getEntityById(companyId).orElseThrow(
                ()-> new RuntimeException("Company not found with id " + companyId)
        );
        Page<CompanyAddress> companyAddresses = companyAddressRepository.findByCompany(pageable, search, company);
        return companyAddresses.map(
                companyAddressMapper::toDto
        );
    }

    public CompanyAddressDTO create(CompanyAddressDTO companyAddressDTO) {
        Company company = companyService.getEntityById(companyAddressDTO.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with id: " +companyAddressDTO.getCompanyId()));
        City city = cityService.getEntityById(companyAddressDTO.getCityId());
        Country country = city.getCountry();

        CompanyAddress companyAddress = companyAddressMapper.toEntity(companyAddressDTO);
        companyAddress.setCountry(country);
        companyAddress.setCity(city);
        companyAddress.setCompany(company);
        companyAddressRepository.save(companyAddress);


        return companyAddressMapper.toDto(companyAddress);
    }

    public void toggleActivate(Long addressId) {
        CompanyAddress companyAddress = companyAddressRepository.findById(addressId).orElseThrow(
                                                    () -> new RuntimeException("Company not found with id: " + addressId)
                                            );
        boolean active = companyAddress.isActive();
        companyAddress.setActive(!active);
        companyAddressRepository.save(companyAddress);
    }

    @Transactional
    public void changeDefaultAddress(Long addressId) {
        companyAddressRepository.clearDefaultAddresses();
        companyAddressRepository.setDefaultAddresses(addressId);
    }

    @Transactional
    public CompanyAddressDTO update(CompanyAddressDTO companyAddressDTO, Long addressId) {
        CompanyAddress companyAddress = companyAddressRepository
                .findById(addressId).orElseThrow(
                    () -> new RuntimeException("Company not found with id: " + addressId)
                );
        City city = cityService.getEntityById(companyAddressDTO.getCityId());
        Country country = city.getCountry();

        companyAddress.setAddressLine1(companyAddressDTO.getAddressLine1());
        companyAddress.setAddressLine2(companyAddressDTO.getAddressLine2());
        companyAddress.setDistrict(companyAddressDTO.getDistrict());
        companyAddress.setName(companyAddressDTO.getName());
        companyAddress.setEmail(companyAddressDTO.getEmail());
        companyAddress.setCity(city);
        companyAddress.setCountry(country);
        companyAddress.setPhone(companyAddressDTO.getPhone());
        companyAddress.setPostalCode(companyAddressDTO.getPostalCode());

        companyAddressRepository.save(companyAddress);
        return companyAddressMapper.toDto(companyAddress);
    }

    public void deleteById(Long addressId) {
        companyAddressRepository.deleteById(addressId);
    }
}
