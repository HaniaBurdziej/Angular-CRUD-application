package com.example.lab6_element.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

import com.example.lab6_element.entity.*;

@Repository
public interface ElementRepository
        extends JpaRepository<Element, UUID> {

    List<Element> findByCategoryId(UUID categoryId);
    void deleteByCategoryId(UUID categoryId);
}
