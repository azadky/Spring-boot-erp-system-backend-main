package org.kilicmarble.erp.web.rest.user;

import org.kilicmarble.erp.dto.response.PermissionDTO;
import org.kilicmarble.erp.dto.response.RoleDTO;
import org.kilicmarble.erp.services.PermissionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }


    @GetMapping("/permissions")
    @PreAuthorize("hasAnyAuthority('LIST_PERMISSIONS')")
    public ResponseEntity<Page<PermissionDTO>> getPermissions(
            Pageable pageable,
            @RequestParam(required = false) String search
    ){
        Page<PermissionDTO> permissionDTOS =  permissionService.getAllPermissions(pageable, search);

        return ResponseEntity.ok(permissionDTOS);
    }

    @GetMapping("/permissions/all")
    @PreAuthorize("hasAnyAuthority('LIST_PERMISSIONS')")
    public ResponseEntity<List<PermissionDTO>> getPermissionsWithoutPage(){
        List<PermissionDTO> permissionDTOSet = permissionService.getAllPermissions();
        return ResponseEntity.ok(permissionDTOSet);
    }

    @PostMapping("/permissions")
    @PreAuthorize("hasAnyAuthority('CREATE_PERMISSON')")
    public ResponseEntity<PermissionDTO> addPermission(@RequestBody PermissionDTO permissionDTO) {
        return ResponseEntity.ok(permissionService.createPermission(permissionDTO));
    }

    @DeleteMapping("/permissions/{permissionId}")
    @PreAuthorize("hasAnyAuthority('DELETE_PERMISSION')")
    public ResponseEntity<Void> deletePermission(@PathVariable("permissionId") Long permissionId) {
        permissionService.deletePermission(permissionId);
        return ResponseEntity.ok().build();
    }



}
