package com.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Konfigürasyon dosyasından ayarları okuma sınıfı
 * Properties dosyalarından değer okuma işlemleri
 */
public class ConfigReader {
    private static Properties props;

    /**
     * Properties dosyasını yükler ve döndürür
     * @return yüklenmiş Properties nesnesi
     */
    public static Properties getProps() {
        if (props == null) {
            props = new Properties();
            try (FileInputStream ip = new FileInputStream("src/test/resources/config.properties")) {
                props.load(ip);
            } catch (IOException e) {
                throw new RuntimeException("config.properties dosyası yüklenemedi", e);
            }
        }
        return props;
    }

    /**
     * Belirtilen anahtar için değer döndürür
     * @param key aranacak anahtar
     * @return anahtarın değeri
     */
    public static String get(String key) {
        return getProps().getProperty(key);
    }
}
