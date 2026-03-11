package com.example.lab6_element.service;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.lab6_element.repository.*;
import com.example.lab6_element.entity.*;

import org.springframework.web.client.RestTemplate;

@Service
public class ElementService {

    private final RestTemplate restTemplate;
    private final ElementRepository repository;

    public ElementService(ElementRepository repository, RestTemplate restTemplate) {

        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Element> findAll() {
        return repository.findAll();
    }

    public List<Element> findByCategoryId(UUID categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    public Element save(Element element) {
        return repository.save(element);
    }

    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    @Transactional
    public void delete(Element el) {
        if (repository.existsById(el.getId())) {
            repository.deleteById(el.getId());
        } else {
            System.out.println("Element not found");
        }
    }

    public Optional<Element> findById(UUID elementId) {
        return repository.findById(elementId);
    }

    public boolean categoryExists(UUID categoryId) {
        try {
            restTemplate.exchange(
                    "http://localhost:8081/categories/" + categoryId,
                    HttpMethod.HEAD,
                    null,
                    Void.class
            );
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }

}
