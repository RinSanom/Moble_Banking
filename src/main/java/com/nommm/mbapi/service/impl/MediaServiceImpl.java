package com.nommm.mbapi.service.impl;

import com.nommm.mbapi.domain.Media;
import com.nommm.mbapi.dto.MediaRespone;
import com.nommm.mbapi.repository.MediaRepository;
import com.nommm.mbapi.service.MediaService;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {
    
    @Value("${media.server-path}")
    private String serverPath;

    @Value("${media.base-uri}")
    private String baseUri;

    private final MediaRepository mediaRepository;
    
    @Override
    public MediaRespone upload(MultipartFile mediaRespone) {
        String nameFile = UUID.randomUUID().toString();
        int lastIndexOf = Objects.requireNonNull(mediaRespone.getOriginalFilename()).lastIndexOf(".");
        String extension = lastIndexOf == -1 ? "" : mediaRespone.getOriginalFilename().substring(lastIndexOf);
        String filename = nameFile + extension;
        Path path = Path.of(serverPath, filename);
        try{
            Files.copy(mediaRespone.getInputStream(), path);
        }catch (Exception e){
            throw new RuntimeException("Error while uploading file", e);
        }

        Media media = new Media();
        media.setName(filename);
        media.setType(mediaRespone.getContentType());

        // Store the file system path in database
        media.setUri(path.toString());

        media = mediaRepository.save(media);
        if (media == null) {
            throw new RuntimeException("Error while saving media to database");
        }

        // Generate browser-accessible URL for the response
        String accessUrl = baseUri + filename;

        return MediaRespone.builder()
                .name(media.getName())
                .type(media.getType())
                .uri(accessUrl)
                .build();
    }

    @Override
    public List<MediaRespone> uploadMultiple(MultipartFile[] files) {
        List<MediaRespone> responses = new ArrayList<>();

        for (MultipartFile file : files) {
            if (file != null && !file.isEmpty()) {
                responses.add(upload(file));
            }
        }

        return responses;
    }

    @Override
    public ResponseEntity<Resource> download(String filename) {
        try {
            Path filePath = Paths.get(serverPath).resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists()) {
                Media media = mediaRepository.findByName(filename)
                    .orElseThrow(() -> new RuntimeException("File not found in database: " + filename));

                String contentType = media.getType();
                if (contentType == null) {
                    contentType = "application/octet-stream";
                }

                return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .body(resource);
            } else {
                throw new RuntimeException("File not found: " + filename);
            }
        } catch (MalformedURLException ex) {
            throw new RuntimeException("Error: " + ex.getMessage());
        }
    }

    @Override
    public void delete(String filename) {
        try {
            Path filePath = Paths.get(serverPath).resolve(filename).normalize();

            // Delete from database first
            Media media = mediaRepository.findByName(filename)
                .orElseThrow(() -> new RuntimeException("File not found in database: " + filename));

            mediaRepository.delete(media);

            // Then delete from file system
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Could not delete file: " + e.getMessage());
        }
    }
}
