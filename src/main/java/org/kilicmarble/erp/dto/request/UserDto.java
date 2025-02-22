package org.kilicmarble.erp.dto.request;

import jakarta.validation.constraints.*;
import org.kilicmarble.erp.config.Constants;
import org.kilicmarble.erp.domain.user.Role;
import org.kilicmarble.erp.domain.user.User;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class UserDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @NotBlank
    @Size(min = 4, max = 50)
    @Pattern(regexp = Constants.LOGIN_REGEX)
    private String username;

    @Size(min = 4, max = 255)
    private String password;

    @Email
    private String email;

    @NotNull
    private String firstName;

    private String lastName;

    private String phone;

    private boolean activated;

    private String langKey;

    private String imageUrl;


    private Set<String> roles = new HashSet<>();

    public UserDto() {
    }

    public UserDto(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.phone = user.getPhone();
        this.activated = user.isActivated();
        Set<Role> rolesFromUser = user.getRoles();
        this.roles = rolesFromUser.stream()
                .map(Role::getRoleName)
                .collect(Collectors.toSet());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank @Size(min = 4, max = 50) @Pattern(regexp = Constants.LOGIN_REGEX) String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank @Size(min = 4, max = 50) @Pattern(regexp = Constants.LOGIN_REGEX) String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password != null && password.isBlank()) {
            throw new IllegalArgumentException("Password boş olamaz!");
        }
        this.password = password;
    }


    public @Email String getEmail() {
        return email;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public @NotNull String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotNull String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isActivated() {
        return activated;
    }

    public void setActivated(boolean activated) {
        this.activated = activated;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public String getLangKey() {
        return langKey;
    }

    public void setLangKey(String langKey) {
        this.langKey = langKey;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
