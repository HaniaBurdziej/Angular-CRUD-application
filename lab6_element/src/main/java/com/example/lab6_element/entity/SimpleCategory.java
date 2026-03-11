package com.example.lab6_element.entity;

import lombok.Getter;

import javax.persistence.*;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name = "categories")
public class SimpleCategory {

    @Id
    @Column(nullable = false, updatable = false, columnDefinition = "BINARY(16)")
    private UUID id;

    @OneToMany(
            mappedBy = "category",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Element> elements;

    public SimpleCategory(UUID id) {
        this.id = id;
    }

    public SimpleCategory() {
    }

    public void setId(UUID id) { this.id = id; }
    public UUID getId() { return id; }
}
