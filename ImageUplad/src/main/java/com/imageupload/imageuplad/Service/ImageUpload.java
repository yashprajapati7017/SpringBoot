package com.imageupload.imageuplad.Service;

import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface ImageUpload {

    String UploadImage(String Path, MultipartFile file) throws IOException;
    InputStream getImage(String Path,String fileName) throws FileNotFoundException;
}
