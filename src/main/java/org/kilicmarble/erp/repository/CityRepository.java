package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.City;
import org.kilicmarble.erp.domain.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    Optional<City> findByName(String name);
    List<City> findByCountry(Country country);

}
