package com.imageupload.imageuplad.ServiceImpl;

import com.imageupload.imageuplad.Service.ImageUpload;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class ImageUploadImp implements ImageUpload {

    @Override
    public String UploadImage(String Path, MultipartFile file) throws IOException {

        String FileName= file.getOriginalFilename();

        String filePath=Path+File.separator+FileName;

        File files=new File(Path);
        if(!files.exists()){
            files.mkdirs();
        }

        Files.copy(file.getInputStream(), Paths.get(filePath));

        return FileName;
    }

    @Override
    public InputStream getImage(String Path, String fileName) throws FileNotFoundException {

        String fullPath=Path+File.separator+fileName;

        InputStream inputStream=new FileInputStream(fullPath);

        return inputStream;
    }

}
