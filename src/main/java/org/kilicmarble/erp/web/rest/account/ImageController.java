package org.kilicmarble.erp.web.rest.account;

import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.kilicmarble.erp.repository.UserRepository;
import org.kilicmarble.erp.security.SecurityUtils;
import org.kilicmarble.erp.utils.FileSaver;
import org.kilicmarble.erp.utils.PathUtil;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api")
public class ImageController {

    private final FileSaver fileSaver;
    private final PathUtil pathUtil;
    private final UserRepository userRepository;

    public ImageController(FileSaver fileSaver, PathUtil pathUtil, UserRepository userRepository) {
        this.fileSaver = fileSaver;
        this.pathUtil = pathUtil;
        this.userRepository = userRepository;
    }

    @GetMapping("/images")
    public ResponseEntity<Resource> getUserImage() throws IOException {

        User user = SecurityUtils.getCurrentUserLogin()
                .flatMap(userRepository::findOneByUsername)
                .orElseThrow();


        Path imagePath = pathUtil.resolveUploadPath(UploadDirectoryType.IMAGE, user.getImageUrl());
        Resource resource = new UrlResource(imagePath.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @GetMapping("/images/{imageName}")
    public ResponseEntity<Resource> getImage(
            @PathVariable String imageName
    ) throws IOException {
        Path imagePath = pathUtil.resolveUploadPath(UploadDirectoryType.IMAGE, imageName);
        Resource resource = new UrlResource(imagePath.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }


//    @PostMapping("/images")
//    public ResponseEntity<String> uploadUserImage(@RequestParam("image") MultipartFile file) throws IOException {
//        String fileName = fileSaver.saveFile(file, UploadDirectoryType.IMAGE);
//        return ResponseEntity.ok(fileName);
//    }
}
