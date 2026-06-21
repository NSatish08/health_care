package com.example.healthcare.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class NutritionController {

    @PostMapping("/api/nutrition/calculate")
    public ResponseEntity<?> calculate(@RequestBody Map<String, Object> payload, HttpSession session) {
        Object user = session.getAttribute("user");
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Unauthorized"));
        }

        int age = toInt(payload.get("age"));
        double weight = toDouble(payload.get("weight"));
        double height = toDouble(payload.get("height"));
        String gender = String.valueOf(payload.getOrDefault("gender", "male"));

        double bmr = 10 * weight + 6.25 * height - 5 * age + ("male".equalsIgnoreCase(gender) ? 5 : -161);
        if (!Double.isFinite(bmr)) bmr = 1500;
        int dailyCalories = (int) Math.round(bmr * 1.2);
        int proteinGrams = Math.max(40, (int) Math.round(weight * 1.6));

        return ResponseEntity.ok(Map.of("dailyCalories", dailyCalories, "proteinGrams", proteinGrams));
    }

    private int toInt(Object o) {
        try {
            if (o == null) return 0;
            return Integer.parseInt(String.valueOf(o));
        } catch (Exception e) {
            return 0;
        }
    }

    private double toDouble(Object o) {
        try {
            if (o == null) return 0;
            return Double.parseDouble(String.valueOf(o));
        } catch (Exception e) {
            return 0;
        }
    }
}
