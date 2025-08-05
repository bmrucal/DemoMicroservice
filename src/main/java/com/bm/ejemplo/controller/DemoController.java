package com.bm.ejemplo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping
    public ResponseEntity<Map<String, String>> getDemo() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Se utilizó el método GET");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> postDemo() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Se utilizó el método POST");
        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<Map<String, String>> putDemo() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Se utilizó el método PUT");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, String>> deleteDemo() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Se utilizó el método DELETE");
        return ResponseEntity.ok(response);
    }
}