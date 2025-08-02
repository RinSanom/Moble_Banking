package com.nommm.mbapi.controller;


import com.nommm.mbapi.dto.MediaRespone;
import com.nommm.mbapi.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/media")
@RequiredArgsConstructor
public class MediaController {
     private final MediaService mediaService;

     @PostMapping
     public MediaRespone upload(@RequestParam("file") MultipartFile file) {
         return mediaService.upload(file);
     }

     @PostMapping("/multiple")
     public List<MediaRespone> uploadMultiple(@RequestParam("files") MultipartFile[] files) {
         return mediaService.uploadMultiple(files);
     }

     @GetMapping("/{filename}")
     public ResponseEntity<Resource> download(@PathVariable String filename) {
         return mediaService.download(filename);
     }

     @DeleteMapping("/{filename}")
     public ResponseEntity<Void> delete(@PathVariable String filename) {
         mediaService.delete(filename);
         return ResponseEntity.noContent().build();
     }
}
