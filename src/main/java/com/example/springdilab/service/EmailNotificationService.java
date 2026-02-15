package com.example.springdilab.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements NotificationService {

    @Override
    public String send(String to, String message) {
        System.out.println("[EMAIL] Mengirim ke " + to + ": " + message);
        return "Email terkirim ke " + to;
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}
