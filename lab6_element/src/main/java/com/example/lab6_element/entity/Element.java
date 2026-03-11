package com.example.lab6_element.entity;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "elements")
public class Element {

    @Id
    @Column(nullable = false, updatable = false, columnDefinition = "BINARY(16)")
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer amount;


    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id")
    private SimpleCategory category;

    public Element() {
    }

    public Element(UUID id, String name, SimpleCategory category, Integer amount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.amount = amount;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public SimpleCategory getCategory() {
        return category;
    }

    public Integer getAmount() { return amount; }

    public void setName(String name) {this.name = name; }

    public void setAmount(Integer amount) {this.amount = amount; }

    public void setCategory(SimpleCategory category) {this.category = category;}
}
