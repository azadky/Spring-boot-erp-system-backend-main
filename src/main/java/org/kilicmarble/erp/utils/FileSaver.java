package org.kilicmarble.erp.utils;

import org.kilicmarble.erp.enums.FileType;
import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileSaver {

    @Value("${file.uploads-dir}")
    private String directory;

    private final PathUtil pathUtil;

    public FileSaver(PathUtil pathUtil) {
        this.pathUtil = pathUtil;
    }


    public String saveFile(MultipartFile file, UploadDirectoryType uploadDirectoryType, FileType fileType) throws IOException {
        Path path = pathUtil.createUploadPath(uploadDirectoryType.getDirectoryName());
        String fileName = generateUniqeFileName(file);
        saveToDisk(file, path, fileName);
        return fileName;
    }

    public String saveFile(MultipartFile file, UploadDirectoryType uploadDirectoryType) throws IOException {
        return saveFile(file, uploadDirectoryType, FileType.IMAGE);
    }

    public String saveFile(MultipartFile file) throws IOException {
        return saveFile(file, UploadDirectoryType.IMAGE, FileType.IMAGE);
    }

    private String generateUniqeFileName(MultipartFile file) {
        return UUID.randomUUID() + "_" + file.getOriginalFilename();
    }

    private void saveToDisk(MultipartFile file, Path path, String fileName) throws IOException {
        Files.copy(file.getInputStream(), path.resolve(fileName));
    }


}
