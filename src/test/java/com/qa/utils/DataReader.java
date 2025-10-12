package com.qa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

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

    /**
     * Geçerli kullanıcı listesini döndürür
     * @return validUsers listesi
     */
    public static List<Map<String, String>> getValidUsers() {
        try {
            JsonNode root = readJson("src/test/resources/data/users.json");
            JsonNode validUsers = root.get("validUsers");
            return MAPPER.convertValue(validUsers, new TypeReference<List<Map<String, String>>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Geçerli kullanıcılar okunamadı", e);
        }
    }

    /**
     * Geçersiz kullanıcı listesini döndürür
     * @return invalidUsers listesi
     */
    public static List<Map<String, String>> getInvalidUsers() {
        try {
            JsonNode root = readJson("src/test/resources/data/users.json");
            JsonNode invalidUsers = root.get("invalidUsers");
            return MAPPER.convertValue(invalidUsers, new TypeReference<List<Map<String, String>>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Geçersiz kullanıcılar okunamadı", e);
        }
    }

    /**
     * Rezervasyon test datalarını döndürür
     * @return rezervasyon listesi
     */
    public static List<Map<String, Object>> getReservations() {
        try {
            JsonNode root = readJson("src/test/resources/data/reservation-data.json");
            JsonNode reservations = root.get("reservations");
            return MAPPER.convertValue(reservations, new TypeReference<List<Map<String, Object>>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Rezervasyon dataları okunamadı", e);
        }
    }

    /**
     * İptal testi için rezervasyon datasını döndürür
     * @return iptal test datası
     */
    public static Map<String, Object> getCancelTestData() {
        try {
            JsonNode root = readJson("src/test/resources/data/reservation-data.json");
            JsonNode cancelData = root.get("cancelTestData");
            return MAPPER.convertValue(cancelData, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            throw new RuntimeException("İptal test datası okunamadı", e);
        }
    }

    /**
     * Validasyon testi için rezervasyon datasını döndürür
     * @return validasyon test datası
     */
    public static Map<String, Object> getValidationTestData() {
        try {
            JsonNode root = readJson("src/test/resources/data/reservation-data.json");
            JsonNode validationData = root.get("validationTestData");
            return MAPPER.convertValue(validationData, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Validasyon test datası okunamadı", e);
        }
    }
}
