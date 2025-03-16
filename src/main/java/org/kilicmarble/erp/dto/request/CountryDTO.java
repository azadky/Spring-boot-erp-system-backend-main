package org.kilicmarble.erp.dto.request;

import jakarta.persistence.*;
import org.kilicmarble.erp.domain.City;

import java.util.List;

public class CountryDTO {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private String code;

    private String flagIcon;

    private List<CityDTO> cities;

    public CountryDTO() {
    }

    public CountryDTO(Long id, String name, String code, String flagIcon, List<CityDTO> cities) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.flagIcon = flagIcon;
        this.cities = cities;
    }

    public String getFlagIcon() {
        return flagIcon;
    }

    public void setFlagIcon(String flagIcon) {
        this.flagIcon = flagIcon;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<CityDTO> getCities() {
        return cities;
    }

    public void setCities(List<CityDTO> cities) {
        this.cities = cities;
    }
}
