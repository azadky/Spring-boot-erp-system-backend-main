package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.AppSettings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppSettingsRepository extends JpaRepository<AppSettings, Long> {
    Optional<AppSettings> findOneById(Long id);
}
