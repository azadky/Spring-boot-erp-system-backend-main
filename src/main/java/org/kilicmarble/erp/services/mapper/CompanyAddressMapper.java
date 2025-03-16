package org.kilicmarble.erp.services.mapper;

import jdk.jfr.Name;
import org.kilicmarble.erp.domain.City;
import org.kilicmarble.erp.domain.Country;
import org.kilicmarble.erp.domain.company.CompanyAddress;
import org.kilicmarble.erp.dto.request.CompanyAddressDTO;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.kilicmarble.erp.repository.CountryRepository;
import org.kilicmarble.erp.repository.CityRepository;
import java.util.Optional;

@Mapper(componentModel = "spring")
public abstract class CompanyAddressMapper implements EntityMapper<CompanyAddressDTO, CompanyAddress> {

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private CityRepository cityRepository;

    @Mapping(source = "companyId", target = "company.id")
    @Mapping(source = "companyName", target = "company.companyName")
    @Mapping(source = "countryName", target = "country", qualifiedByName = "stringToCountry")
    @Mapping(source = "cityName", target = "city", qualifiedByName = "stringToCity")
    public abstract CompanyAddress toEntity(CompanyAddressDTO companyAddressDTO);

    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.companyName", target = "companyName")
    @Mapping(source = "country", target = "countryName", qualifiedByName = "countryToString")
    @Mapping(source = "city", target = "cityName", qualifiedByName = "cityToString")
    @Mapping(source = "city", target = "cityId", qualifiedByName = "cityToID")
    @Mapping(source = "country", target = "countryId", qualifiedByName = "countryToID")
    public abstract CompanyAddressDTO toDto(CompanyAddress companyAddress);

    @Override
    public abstract void partialUpdate(@MappingTarget CompanyAddress entity, CompanyAddressDTO dto);

    @Named("stringToCountry")
    public Country stringToCountry(String countryName) {
        if (countryName == null || countryName.isEmpty()) {
            return null;
        }
        Optional<Country> country = countryRepository.findByName(countryName);
        return country.orElse(null);
    }

    @Named("countryToString")
    public String countryToString(Country country) {
        return country != null ? country.getName() : null;
    }

    @Named("stringToCity")
    public City stringToCity(String cityName) {
        if (cityName == null || cityName.isEmpty()) {
            return null;
        }
        Optional<City> city = cityRepository.findByName(cityName);
        return city.orElse(null);
    }

    @Named("cityToString")
    public String cityToString(City city) {
        return city != null ? city.getName() : null;
    }

    @Named("cityToID")
    public Long cityToID(City city) {
        return city != null ? city.getId() : null;
    }

    @Named("countryToID")
    public Long countryToID(Country country) {
        return country != null ? country.getId() : null;
    }

    @Named("idToCity")
    public City idToCity(Long id) {
        if(id == null) {
            return null;
        }
        Optional<City> city = cityRepository.findById(id);
        return city.orElse(null);
    }

    @Named("idToCountry")
    public Country idToCountry(Long id) {
        if(id == null) {
            return null;
        }

        Optional<Country> country = countryRepository.findById(id);
        return country.orElse(null);
    }

}
