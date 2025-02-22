package org.kilicmarble.erp.domain.user;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.proxy.HibernateProxy;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "permission")
public class Permission extends AbstractAuditingEntity<Long> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(nullable = false, unique = true)
    private String permissionName;

    @Size(max = 255)
    private String description;

    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
    private Set<Role> roles = new HashSet<>();

    @NotNull
    private String path;

    @NotNull
    private String method;

    public Permission() {

    }

    public Permission(Long id, String permissionName, String description, Set<Role> roles, String path) {
        this.id = id;
        this.permissionName = permissionName;
        this.description = description;
        this.roles = roles;
        this.path = path;
    }

    @Override
    public Long getId(){
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Permission that = (Permission) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public Permission(Long id, String description, Set<Role> roles, String permissionName) {
        this.id = id;
        this.description = description;
        this.roles = roles;
        this.permissionName = permissionName;
    }

    @PreRemove
    public void removeRolesAssociations(){
        for (Role role : new HashSet<>(roles)) {
            role.getPermissions().remove(this);
        }
    }

    public void addRole(Role role) {
        roles.add(role);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull @Size(max = 100) String getPermissionName() {
        return permissionName;
    }

    public void setPermissionName(@NotNull @Size(max = 100) String permissionName) {
        this.permissionName = permissionName;
    }

    public @Size(max = 255) String getDescription() {
        return description;
    }

    public void setDescription(@Size(max = 255) String description) {
        this.description = description;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public @NotNull String getPath() {
        return path;
    }

    public void setPath(@NotNull String path) {
        this.path = path;
    }

    public @NotNull String getMethod() {
        return method;
    }

    public void setMethod(@NotNull String method) {
        this.method = method;
    }
}
