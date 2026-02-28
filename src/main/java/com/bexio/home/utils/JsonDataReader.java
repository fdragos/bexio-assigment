package main.java.com.bexio.home.utils;

import java.nio.file.Files;
import java.nio.file.Path;

public class JsonDataReader {
    public static String getJsonString(String filePath) {
        try {
            return new String(Files.readAllBytes(Path.get("src/test/resources/testdata" + filePath)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON from: " + filePath);
        }
    }
}