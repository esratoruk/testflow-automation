package com.qa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

/**
 * JSON test verisi okuma sınıfı
 * Jackson kütüphanesi ile JSON dosyalarını okuma işlemleri
 */
public class DataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Belirtilen yoldaki JSON dosyasını okur
     * @param path JSON dosyasının yolu
     * @return okunan JSON verisi
     */
    public static JsonNode readJson(String path) {
        try {
            return MAPPER.readTree(new File(path));
        } catch (IOException e) {
            throw new RuntimeException("JSON okunamadı: " + path, e);
        }
    }
}
