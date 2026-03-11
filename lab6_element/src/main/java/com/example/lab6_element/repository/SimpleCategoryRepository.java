package com.example.lab6_element.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lab6_element.entity.*;

import java.util.UUID;

@Repository
public interface SimpleCategoryRepository extends JpaRepository<SimpleCategory, UUID> {
}
