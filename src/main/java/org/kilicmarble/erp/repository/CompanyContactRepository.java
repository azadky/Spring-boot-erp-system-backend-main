package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.company.Company;
import org.kilicmarble.erp.domain.company.CompanyContact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyContactRepository extends JpaRepository<CompanyContact, Long> {

    @Query("SELECT cc FROM CompanyContact cc " +
            "WHERE cc.company = :company " +
            "AND (:search IS NULL OR LOWER(CAST(cc.email AS string)) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(CAST(cc.address AS string)) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(CAST(cc.fullName AS string)) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(CAST(cc.jobTitle AS string)) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(CAST(cc.notes AS string)) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(CAST(cc.phone AS string)) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<CompanyContact> getByCompany(
            @Param("search") String search,
            @Param("company") Company company,
            Pageable pageable
    );

    @Modifying
    @Query("update CompanyContact cc SET cc.isDefault=false where cc.company = :company")
    void clearDefaultContact(@Param("company") Company company);

    @Modifying
    @Query("UPDATE CompanyContact  cc SET cc.isDefault = true where cc.id = :contactId")
    void setDefaultContact(@Param("contactId") Long contactId);

    Optional<CompanyContact> findByCompanyIdAndId(Long companyId, Long contactId);
}
