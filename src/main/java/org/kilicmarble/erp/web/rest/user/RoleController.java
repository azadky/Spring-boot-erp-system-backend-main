package org.kilicmarble.erp.web.rest.user;

import jakarta.validation.Valid;
import org.kilicmarble.erp.dto.request.CreateRoleDTO;
import org.kilicmarble.erp.dto.response.RoleDTO;
import org.kilicmarble.erp.services.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.RoleNotFoundException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }


    @GetMapping("/role")
    public ResponseEntity<List<RoleDTO>> getAllRoles(){
        List<RoleDTO> roles = roleService.getAllRolesWithPermissions();
        return ResponseEntity.ok(roles);
    }

    @PostMapping("/role")
    @PreAuthorize("hasAnyAuthority('CREATE_ROLE')")
    public ResponseEntity<RoleDTO> createRole(@RequestBody @Valid CreateRoleDTO roleDTO){
        roleService.createRole(roleDTO);
        return ResponseEntity.ok(null);
    }

    @GetMapping("/role/{id}")
    public ResponseEntity<RoleDTO> getRoleById(@PathVariable("id") Long id){
        RoleDTO roleDTO = roleService.getRoleById(id);
        return ResponseEntity.ok(roleDTO);
    }

    @PutMapping("/role")
    @PreAuthorize("hasAnyAuthority('UPDATE_ROLE')")
    public ResponseEntity<RoleDTO> updateRole(@RequestBody @Valid RoleDTO roleDTO){
        RoleDTO updatedRole = roleService.updateRole(roleDTO);
        return ResponseEntity.ok(updatedRole);
    }

    @DeleteMapping("/role/{roleId}")
    @PreAuthorize("hasAnyAuthority('DELETE_ROLE')")
    public ResponseEntity<Void> deleteRole(@PathVariable Long roleId){
        roleService.deleteRoleById(roleId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/role/{permissionName}/{roleName}")
    @PreAuthorize("hasAnyAuthority('EDIT_ROLE_PERMISSION')")
    public ResponseEntity<Void> toggleRolePermission(@PathVariable String permissionName, @PathVariable String roleName) throws RoleNotFoundException {
        roleService.toggleRolePermission(permissionName, roleName);
        return ResponseEntity.ok().build();
    }


}
