package com.example.demo.controller;

import com.example.demo.service.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.io.IOException;

@RestController
@RequestMapping("/api/s3")
@RequiredArgsConstructor
public class S3Controller {
    private final S3Service s3Service;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws IOException{
        String key = s3Service.uploadFile(file);
        return ResponseEntity.ok("upload successfully" + key);
    }

    @GetMapping("/download")
    public ResponseEntity<InputStreamResource> download(@RequestParam String key){
        ResponseInputStream<GetObjectResponse> stream = s3Service.downloadFile(key);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attach; fileName=" + key).body(new InputStreamResource(stream));
    }
}
