package com.ecommerce.Ecommerce_Project.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {
    String uploadImage(MultipartFile image, String fileName) throws IOException;
}
