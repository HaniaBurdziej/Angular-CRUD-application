package com.example.lab6_element.dto;
import java.util.UUID;

public class ElementListDto {
    private UUID id;
    private String name;

    public ElementListDto(UUID id, String name) {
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