package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.City;
import org.kilicmarble.erp.domain.Country;
import org.kilicmarble.erp.dto.request.CityDTO;
import org.kilicmarble.erp.dto.request.CompanyAddressDTO;
import org.kilicmarble.erp.repository.CityRepository;
import org.kilicmarble.erp.repository.CountryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CityService {
    private final CityRepository cityRepository;
    private final CountryService countryService;
    private final CountryRepository countryRepository;


    public CityService(CityRepository cityRepository, CountryService countryService, CountryRepository countryRepository) {
        this.cityRepository = cityRepository;
        this.countryService = countryService;
        this.countryRepository = countryRepository;
    }

    @Transactional
    public List<CityDTO> findAllByCountry(Long countryId) {
        Country country = countryRepository
                .findById(countryId)
                .orElseThrow( () -> new RuntimeException(String.format("Country not found with id %s", countryId)));

        return cityRepository
                .findByCountry(country)
                .stream()
                .map(CityDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public CityDTO create(CityDTO cityDTO) {
        Country country = countryRepository.findById(cityDTO.getCountryId())
                .orElseThrow(() -> new RuntimeException(String.format("Country not found with id %s", cityDTO.getCountryId())));
        City city = new City();
        city.setCountry(country);
        city.setName(cityDTO.getName());
        city.setPostalCode(cityDTO.getPostalCode());
        cityRepository.save(city);
        return new CityDTO(city);
    }

    public City getEntityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow( () -> new RuntimeException(String.format("City not found with id %s", id)));
    }

    public CityDTO findById(Long id) {
        Optional<City> city = cityRepository.findById(id);
        return city.map(CityDTO::new).orElse(null);
    }

    public CityDTO update(CityDTO cityDTO) {
        City city = cityRepository
                .findById(cityDTO.getId())
                .orElseThrow(() -> new RuntimeException(String.format("City not found with id %s", cityDTO.getCountryId())));
        Country country = countryRepository
                .findById(cityDTO.getCountryId())
                .orElseThrow(() -> new RuntimeException(String.format("Country not found with id %s", cityDTO.getCountryId())));

        city.setName(cityDTO.getName());
        city.setPostalCode(cityDTO.getPostalCode());
        city.setCountry(country);
        cityRepository.save(city);
        return new CityDTO(city);

    }
}
