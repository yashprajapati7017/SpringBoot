package com.imageupload.imageuplad.ControllerHandling;

import com.imageupload.imageuplad.Service.ImageUpload;
import com.imageupload.imageuplad.ServiceImpl.ImageUploadImp;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

@RestController
public class ImageController {

    @Value("${project.image}")
    private String filePath;

    private ImageUploadImp  imageUploadImp;

    public ImageController(ImageUploadImp imageUploadImp) {
        this.imageUploadImp = imageUploadImp;
    }

    @PostMapping("/image")
    public ResponseEntity<String> ImageUpload(@RequestParam MultipartFile file){

        try {
            String result = imageUploadImp.UploadImage(filePath, file);
        }catch (Exception e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Image Uploaded sucessfully");
    }

    @GetMapping("/image/{image}")
    public void fatchImage(@PathVariable String image,
                           HttpServletResponse response) throws IOException {

         InputStream inputStream= imageUploadImp.getImage(filePath,image);
         response.setContentType(MediaType.IMAGE_JPEG_VALUE);
         StreamUtils.copy(inputStream,response.getOutputStream());


    }
}
