package com.example.lab6_category.dto;

import java.util.UUID;

public class CategoryReadDto {
    private UUID id;
    private String name;

    public CategoryReadDto(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}