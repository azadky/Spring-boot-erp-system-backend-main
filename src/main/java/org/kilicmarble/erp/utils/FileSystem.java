package org.kilicmarble.erp.utils;

import io.swagger.v3.core.util.PathUtils;
import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class FileSystem {

    private final PathUtil pathUtil;

    public FileSystem(PathUtil pathUtil) {
        this.pathUtil = pathUtil;
    }

    public void deleteFile(UploadDirectoryType uploadDirectoryType, String fileName) throws IOException {
        Path path = pathUtil.resolveUploadPath(uploadDirectoryType, fileName);
        if (Files.exists(path)) {
            Files.delete(path);
        }
    }


}
