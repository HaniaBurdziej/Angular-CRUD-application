package com.example.lab6_element.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import com.example.lab6_element.entity.*;
import com.example.lab6_element.repository.*;

@RestController
@RequestMapping("/simplecategories")
public class SimpleCategoryController {

    private final SimpleCategoryRepository categoryRepository;
    private final ElementRepository elementRepository;

    public SimpleCategoryController(
            SimpleCategoryRepository categoryRepository,
            ElementRepository elementRepository) {
        this.categoryRepository = categoryRepository;
        this.elementRepository = elementRepository;
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> onCategoryCreated(@PathVariable UUID id) {
        SimpleCategory category = new SimpleCategory(id);
        categoryRepository.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public void onCategoryDeleted(@PathVariable UUID id) {
        categoryRepository.deleteById(id);
    }
}