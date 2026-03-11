package com.example.lab6_element.dto;

public class ElementCreateUpdateDto {
    private String name;
    private Integer amount;

    public String getName() {
        return name;
    }

    public void setName(String name) { this.name = name; }

    public Integer getAmount() { return amount; }

    public void setAmount(Integer amount) { this.amount = amount; }
}
