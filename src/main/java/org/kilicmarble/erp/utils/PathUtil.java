package org.kilicmarble.erp.utils;

import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PathUtil {

    @Value("${file.uploads-dir}")
    private String directory;

    public Path createUploadPath(String subDirectory) throws IOException {
        Path path = Paths.get(directory + normalizeSubDirectory(subDirectory));
        if(!Files.exists(path))
            Files.createDirectories(path);
        return path;
    }

    public Path resolveUploadPath(UploadDirectoryType uploadDirectoryType, String fileName) throws IOException {
        String basePath = directory;

        Path path = Paths.get(basePath + normalizeSubDirectory(uploadDirectoryType.getDirectoryName()));

        if (!Files.exists(path)) {
            throw new FileNotFoundException(basePath + normalizeSubDirectory(uploadDirectoryType.getDirectoryName()));
        }
        return path.resolve(fileName);
    }


    private String normalizeSubDirectory(String subDirectory){
        return (subDirectory == null) ? "" : subDirectory;
    }

    public void setBaseDirectory(String baseDirectory) {
        directory = baseDirectory.endsWith("/") ? baseDirectory : baseDirectory + "/";
    }

    public String getBaseDirectory() {
        return directory;
    }

}
