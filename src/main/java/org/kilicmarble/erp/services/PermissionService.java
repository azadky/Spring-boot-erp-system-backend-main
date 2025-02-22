package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.user.Permission;
import org.kilicmarble.erp.dto.response.PermissionDTO;
import org.kilicmarble.erp.repository.PermissionRepository;
import org.kilicmarble.erp.web.rest.errors.PermissionNameAlreadyExists;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionService {

    private final PermissionRepository permissionRepository;

    public PermissionService(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Transactional(readOnly = true)
    public Page<PermissionDTO> getAllPermissions(Pageable pageable, String search) {
        var sss = permissionRepository.findAllBySearch(pageable, search);
        System.out.println(sss.getContent());
        return permissionRepository.findAllBySearch(pageable, search)
                .map(PermissionDTO::new);
    }

    @Transactional(readOnly = true)
    public List<PermissionDTO> getAllPermissions() {
        return permissionRepository.findAll().stream()
                .map(PermissionDTO::new)
                .sorted(Comparator.comparing(PermissionDTO::getPath).reversed())
                .collect(Collectors.toList());

    }


    @Transactional
    public PermissionDTO createPermission(PermissionDTO permissionDTO) {
        permissionRepository.findByPermissionName(permissionDTO.getPermissionName())
                .ifPresent(p -> {
                    throw new PermissionNameAlreadyExists();
                });
        Permission p = new Permission();
        p.setPermissionName(permissionDTO.getPermissionName());
        p.setDescription(permissionDTO.getDescription());
        p.setMethod(permissionDTO.getMethod());
        p.setPath(permissionDTO.getPath());
        permissionRepository.save(p);
        return new PermissionDTO(p);
    }

    public void deletePermission(Long permissionId) {
        permissionRepository.deleteById(permissionId);
    }
}
