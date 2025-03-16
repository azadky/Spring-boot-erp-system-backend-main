package org.kilicmarble.erp.dto.request;

import org.kilicmarble.erp.domain.City;

public class CityDTO {

    private Long id;

    private String name;

    private String postalCode;

    private String countryName;

    private Long countryId;

    public CityDTO() {
    }

    public CityDTO(City city) {
        this.id = city.getId();
        this.name = city.getName();
        this.postalCode = city.getPostalCode();
        this.countryName = city.getCountry().getName();
        this.countryId = city.getCountry().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }
}
