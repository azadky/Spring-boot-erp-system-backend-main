package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.domain.company.CompanyAddress;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyAddressRepository extends JpaRepository<CompanyAddress, Long> {

    @Query(
          "SELECT a FROM CompanyAddress a " +
                  "JOIN a.company c " +
                  "JOIN a.city city " +
                  "JOIN a.country country " +
                  "WHERE "+
                  "a.company = :company AND ("+
          "(:search IS NULL OR LOWER(a.addressLine1) LIKE LOWER(CONCAT('%', :search, '%'))) OR " +
                  "LOWER(a.addressLine2) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(a.company.companyName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(a.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(c.companyName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(country.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(city.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(a.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
                  "LOWER(a.postalCode) LIKE LOWER(CONCAT('%', :search, '%'))) "
    )
    Page<CompanyAddress> findByCompany(Pageable pageable, @Param("search") String search, @Param("company") Company company);

    @Modifying
    @Query("update CompanyAddress ca SET ca.isDefault=false where ca.isDefault=true")
    void clearDefaultAddresses();

    @Modifying
    @Query("update CompanyAddress ca SET ca.isDefault =true where ca.id= :addressId")
    void setDefaultAddresses(@Param("addressId") Long addressId);
}
