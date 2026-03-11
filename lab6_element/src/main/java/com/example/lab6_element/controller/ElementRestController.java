package com.example.lab6_element.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.lab6_element.service.*;
import com.example.lab6_element.dto.*;
import com.example.lab6_element.entity.*;

@RestController
@RequestMapping("/categories/{categoryId}/elements")
public class ElementRestController {

    private final ElementService elementService;

    public ElementRestController(ElementService elementService) {
        this.elementService = elementService;
    }

    @GetMapping
    public ResponseEntity<List<ElementListDto>> getAll(@PathVariable UUID categoryId) {

        if(!elementService.categoryExists(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        List<ElementListDto> list =
                elementService.findByCategoryId(categoryId)
                .stream()
                .map(e -> new ElementListDto(e.getId(), e.getName()))
                .toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{elementId}")
    public ResponseEntity<ElementReadDto> getOne(
            @PathVariable UUID categoryId,
            @PathVariable UUID elementId) {

        if(!elementService.categoryExists(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        Optional<Element> elementOpt = elementService.findById(elementId);
        if (elementOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Element element = elementOpt.get();

        if (!element.getCategory().getId().equals(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        ElementReadDto dto = new ElementReadDto(
                element.getId(),
                element.getName(),
                element.getCategory().getId(),
                element.getAmount()
        );

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<Void> create(@PathVariable UUID categoryId,
                                       @RequestBody ElementCreateUpdateDto dto) {

        Element e = new Element();
        SimpleCategory c = new SimpleCategory(categoryId);
        e.setName(dto.getName());
        e.setAmount(dto.getAmount());
        e.setCategory(c);
        elementService.save(e);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{elementId}")
    public ResponseEntity<Void> update(
            @PathVariable UUID categoryId,
            @PathVariable UUID elementId,
            @RequestBody ElementCreateUpdateDto dto) {

       if(!elementService.categoryExists(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        Optional<Element> elementO = elementService.findById(elementId);
        if (elementO.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Element element = elementO.get();

        if (!element.getCategory().getId().equals(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        element.setName(dto.getName());
        element.setAmount(dto.getAmount());

        elementService.save(element);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{elementId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID categoryId,
            @PathVariable UUID elementId) {

        if(!elementService.categoryExists(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        Optional<Element> elementOpt = elementService.findById(elementId);
        if (elementOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Element element = elementOpt.get();

        if (!element.getCategory().getId().equals(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        elementService.deleteById(elementId);

        return ResponseEntity.noContent().build();
    }
}