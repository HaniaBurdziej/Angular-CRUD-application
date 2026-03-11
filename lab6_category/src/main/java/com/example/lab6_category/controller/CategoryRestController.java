package com.example.lab6_category.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.example.lab6_category.dto.*;
import com.example.lab6_category.service.*;
import com.example.lab6_category.entity.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoryRestController {

    private final CategoryService categoryService;

    private final RestTemplate restTemplate;

    public CategoryRestController(CategoryService categoryService,RestTemplate restTemplate) {
        this.categoryService = categoryService;
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<CategoryListDto> getAll() {
        return categoryService.findAll().stream()
                .map(c -> new CategoryListDto(c.getId(), c.getName()))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryReadDto> getOne(@PathVariable UUID id) {
        return categoryService.findById(id)
                .map(c -> ResponseEntity.ok(
                        new CategoryReadDto(c.getId(), c.getName())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody CategoryCreateUpdateDto dto) {
        Category c = new Category();
        c.setName(dto.getName());
        categoryService.save(c);
        restTemplate.postForLocation(
                "http://localhost:8082/simplecategories/{id}",
                HttpEntity.EMPTY,
                c.getId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{Id}")
    public ResponseEntity<Void> update(
            @PathVariable UUID Id,
            @RequestBody CategoryCreateUpdateDto dto) {

        Optional<Category> categoryO = categoryService.findById(Id);
        if (categoryO.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Category category = categoryO.get();
        category.setName(dto.getName());

        categoryService.save(category);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        restTemplate.delete(
                "http://localhost:8082/simplecategories/{id}",
                id
        );
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}