package org.kilicmarble.erp.services;

import org.kilicmarble.erp.dto.request.CountryDTO;
import org.kilicmarble.erp.repository.CountryRepository;
import org.kilicmarble.erp.services.mapper.CountryMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CountryService {


    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    public CountryService(CountryRepository countryRepository, CountryMapper countryMapper) {
        this.countryRepository = countryRepository;
        this.countryMapper = countryMapper;
    }

    @Transactional
    public List<CountryDTO> findAll() {

        return countryRepository.findAll()
                .stream()
                .map(countryMapper::toDto)
                .toList();
    }
}
