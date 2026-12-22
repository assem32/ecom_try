package com.ecom.ecom.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;


public interface FileService {
    String updateImagePath(String path, MultipartFile file) throws IOException;
}
