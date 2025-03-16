package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.company.CompanyContact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyContactRepository extends JpaRepository<CompanyContact, Long> {
}
