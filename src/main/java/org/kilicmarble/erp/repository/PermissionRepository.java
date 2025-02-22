package org.kilicmarble.erp.repository;

import org.kilicmarble.erp.domain.user.Permission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Optional<Permission> findByPermissionName(String key);

    Set<Permission> findByPermissionNameIn(List<String> keys);
    @Query("SELECT u FROM Permission u WHERE " +
            "(:search IS NULL OR LOWER(u.permissionName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(u.description) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(u.path) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(u.method) LIKE LOWER(CONCAT('%', :search, '%')))" )
    Page<Permission> findAllBySearch(Pageable pageable, String search);
}
