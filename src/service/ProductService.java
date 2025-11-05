package com.johnverz.webdev1_g1.service;

import com.johnverz.webdev1_g1.dto.CarDTO;
import com.johnverz.webdev1_g1.exception.ResourceNotFoundException;
import com.johnverz.webdev1_g1.model.Car;
import com.johnverz.webdev1_g1.repository.CarRepository;

import org.springframework.security.access.method.P;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product findById(int id){
        return repository.findById(id).orElse(null);
    }

    public Product save(ProductDTO productDTO){
        Product newProduct = new Product();
        newProduct.setModel(productDTO.getModel());
        newProduct.setYear(productDTO.getYear());
        newProduct.setColor(productDTO.getColor());
        newProduct.setMake(productDTO.getMake());
        return repository.save(newProduct);
    }

    public Product updateProduct(Product product, ProductDTO productDTO){
        product.setModel(productDTO.getModel());
        product.setYear(productDTO.getYear());
        product.setColor(productDTO.getColor());
        product.setMake(productDTO.getMake());
        return repository.save(product);
    }

    public void deleteProduct(int id){
        repository.deleteById(id);
    }
}
