package com.example.lab6_category.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.lab6_category.entity.*;
import com.example.lab6_category.repository.*;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category save(Category category) {
        return repository.save(category);
    }

    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    public Optional<Category> findById(UUID id) {
        return repository.findById(id);
    }
}
