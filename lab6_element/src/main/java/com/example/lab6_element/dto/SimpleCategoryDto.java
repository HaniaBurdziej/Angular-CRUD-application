package com.example.lab6_element.dto;
import java.util.UUID;

public class SimpleCategoryDto {
    private UUID id;

    public SimpleCategoryDto(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) { this.id = id; }
}
