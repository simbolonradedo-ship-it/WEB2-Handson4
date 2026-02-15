package com.example.springdilab.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class StoreInfoService {

    @Value("${app.store.name:Toko Spring}")
    private String storeName;

    @Value("${app.store.open-hour:08:00}")
    private String openHour;

    @Value("${app.store.close-hour:21:00}")
    private String closeHour;

    public Map<String, String> getStoreInfo() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("name", storeName);
        info.put("openHour", openHour);
        info.put("closeHour", closeHour);
        return info;
    }
}
