package com.example.lab6_element.dto;

import java.util.UUID;

public class ElementReadDto {
    private UUID id;
    private String name;
    private Integer amount;
    private UUID categoryId;

    public ElementReadDto(UUID id, String name, UUID categoryId, Integer amount) {
        this.id = id;
        this.name = name;
        this.categoryId = categoryId;
        this.amount = amount;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getAmount() {
        return amount;
    }

    public UUID getCategoryId() {
        return categoryId;
    }
}