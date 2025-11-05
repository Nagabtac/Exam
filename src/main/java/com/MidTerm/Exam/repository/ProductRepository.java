package com.MidTerm.Exam.repository;

import com.MidTerm.Exam.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}

