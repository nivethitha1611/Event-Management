package com.example.eventmgmt.util;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class QrTokenGenerator {
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
