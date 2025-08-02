package com.nommm.mbapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class MediaStorageInitializer implements CommandLineRunner {

    @Value("${media.server-path}")
    private String uploadDir;

    @Override
    public void run(String... args) throws Exception {
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }
}
