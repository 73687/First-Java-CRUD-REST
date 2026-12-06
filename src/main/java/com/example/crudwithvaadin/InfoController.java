package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    @GetMapping
    public Map<String, String> getAppInfo() {
        return Map.of(
                "studentId", "73687",
                "applicationName", "First-Java-CRUD-REST",
                "version", "1.0.0"
        );
    }
}