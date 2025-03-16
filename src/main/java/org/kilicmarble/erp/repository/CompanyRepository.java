package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.company.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    @Query(
            "SELECT c FROM Company c WHERE " +
                    "(:search IS NULL OR LOWER(c.companyName) LIKE LOWER(CONCAT('%', :search, '%')) " +
                    "OR LOWER(c.taxNumber) LIKE LOWER(CONCAT('%', :search, '%')) " +
                    "OR LOWER(c.email) LIKE LOWER(CONCAT('%', :search, '%')) " +
                    "OR LOWER(c.website) LIKE LOWER(CONCAT('%', :search, '%')) )"
    )
    Page<Company> getAllPaginate(@Param("search") String search, Pageable pageable);

    Optional<Company> findByCompanyName(String companyName);

    Optional<Company> findByTaxNumber(String taxNumber);
}
