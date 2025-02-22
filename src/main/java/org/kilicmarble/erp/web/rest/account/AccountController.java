package org.kilicmarble.erp.web.rest.account;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.kilicmarble.erp.dto.request.ChangePasswordDTO;
import org.kilicmarble.erp.dto.request.UserDto;
import org.kilicmarble.erp.repository.UserRepository;
import org.kilicmarble.erp.services.UserService;
import org.kilicmarble.erp.services.error.InvalidPasswordException;
import org.kilicmarble.erp.utils.FileSaver;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class AccountController {

    private final FileSaver fileSaver;

    private static class AccountControllerException extends RuntimeException {
        public AccountControllerException(String message) {
            super(message);
        }
    }

    private final UserRepository userRepository;
    private final UserService userService;

    public AccountController(FileSaver fileSaver, UserRepository userRepository, UserService userService) {
        this.fileSaver = fileSaver;
        this.userRepository = userRepository;
        this.userService = userService;
    }


    @GetMapping("/account")
    public UserDto getAccount(){
        return userService
                .getUserWithAuthorities()
                .map(UserDto::new)
                .orElseThrow(() -> new AccountControllerException("User could not be found"));
    }

    @PutMapping("/account")
    public UserDto updateProfile(
            @Valid @RequestPart("updateProfileDTO") String updateProfileString,
            @RequestPart(value = "imageUrl",required = false) MultipartFile image){
        ObjectMapper mapper = new ObjectMapper();
        try {
            UserDto updateProfileDTO = mapper.readValue(updateProfileString, UserDto.class);

            return userService.updateAccount(updateProfileDTO, image);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @PostMapping("/account/change-password")
    public ResponseEntity<Map<String, String>> changePassword(@Valid  @RequestBody ChangePasswordDTO changePasswordDTO) {
        try{
            userService.changePassword(changePasswordDTO.getOldPassword(), changePasswordDTO.getNewPassword());
        }catch (InvalidPasswordException e){
            throw e;
        }
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }



}
