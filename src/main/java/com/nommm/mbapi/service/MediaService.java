package com.nommm.mbapi.service;

import com.nommm.mbapi.dto.MediaRespone;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {
    MediaRespone upload(MultipartFile mediaRespone);

    List<MediaRespone> uploadMultiple(MultipartFile[] files);

    ResponseEntity<Resource> download(String filename);

    void delete(String filename);
}
