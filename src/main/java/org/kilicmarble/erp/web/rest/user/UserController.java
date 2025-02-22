package org.kilicmarble.erp.web.rest.user;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.dto.request.UserDto;
import org.kilicmarble.erp.repository.UserRepository;
import org.kilicmarble.erp.security.AuthoritiesConstants;
import org.kilicmarble.erp.services.UserService;
import org.kilicmarble.erp.web.rest.errors.EmailAlreadyUsedException;
import org.kilicmarble.erp.web.rest.errors.UsernameAlreadyUsedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;

/**
 * REST Controller for managing user operations in the admin module of the API.
 * This controller manages various user-related operations including creating,
 * updating, deleting, retrieving users, and toggling user activation status.
 */
@RestController
@RequestMapping("/api/admin")
public class UserController {

    private static final List<String> ALLOWED_ORDERED_PROPERTIES = Collections.unmodifiableList(
            Arrays.asList(
                    "id",
                    "username",
                    "firstName",
                    "lastName",
                    "createdDate",
                    "lastModifiedBy",
                    "email",
                    "activated",
                    "roles"
            )
    );

    private final UserRepository userRepository;
    private final UserService userService;
    private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

    @Value("${azadkaya.clientApp.name}")
    private String appName;

    public UserController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }


    @PostMapping("/users")
    @PreAuthorize("hasAuthority('CREATE_USER')")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) throws BadRequestException, URISyntaxException {
        if(userDto.getId() != null) {
            throw new BadRequestException(String.format("User id is already set %id", userDto.getId()));
        }else if (userRepository.findOneByUsername(userDto.getUsername().toLowerCase()).isPresent()){
            throw new UsernameAlreadyUsedException();
        }else if(userRepository.findOneByEmailIgnoreCase(userDto.getEmail().toLowerCase()).isPresent()){
            throw new EmailAlreadyUsedException();
        }else{
            UserDto newUser = userService.createUser(userDto);
            return ResponseEntity.created(new URI("/api/admin/users/" + newUser.getId()))
                    .headers(HeaderUtil.createAlert(appName, "userManagemenet.created", newUser.getUsername()))
                    .body(newUser);
        }
    }

    @PutMapping("/users/{userId}")
    @PreAuthorize("hasAnyAuthority('UPDATE_USER')")
    public ResponseEntity<UserDto> updateUser(
            @RequestBody @Valid UserDto userDto,
            @PathVariable Long userId
    ){
        Optional<UserDto> savedUserDto = userService.updateUser(userId, userDto);

        return ResponseUtil.wrapOrNotFound(
            savedUserDto,
            HeaderUtil.createAlert(appName, "userManagement.updated", userDto.getUsername())
        );
    }

    @GetMapping("/users")
    @PreAuthorize("hasAnyAuthority('LIST_ALL_USERS')")
    public ResponseEntity<Page<UserDto>> getUsers(
            @RequestParam(defaultValue = "") String search,
            @ParameterObject  Pageable pageable
    ) {
        LOG.info("REST request to get all USER for an admin");
        if(!onlyContainsAllowedProperties(pageable)){
            return ResponseEntity.badRequest().build();
        }

        final Page<UserDto> page =userService.getAllManagedUsers(pageable, search);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return new ResponseEntity<>(page, headers, HttpStatus.OK);
    }

    private boolean onlyContainsAllowedProperties(Pageable pageable){
        return pageable.getSort().stream().map(Sort.Order::getProperty).allMatch(ALLOWED_ORDERED_PROPERTIES::contains);
    }

    @PatchMapping("/users/{id}/toggle-activation")
    @PreAuthorize("hasAuthority('UPDATE_USER')")
    public ResponseEntity<Void> toggleActivation(@PathVariable Long id){
        try{
            userService.toggleUserActivation(id);
            return ResponseEntity.noContent().build();
        }catch (RuntimeException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasAnyAuthority('DELETE_USER')")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id){
        try{
            userService.deleteUserById(id);
            return ResponseEntity.noContent().build();
        }catch (RuntimeException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
