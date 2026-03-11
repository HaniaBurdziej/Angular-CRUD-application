package com.example.lab6_category.entity;

import javax.persistence.*;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name = "categories")
public class Category {

    @Id
    @Column(nullable = false, updatable = false, columnDefinition = "BINARY(16)")
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    public Category() {
    }

    public Category(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {this.name = name;}
}
