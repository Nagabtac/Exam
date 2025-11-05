package com.MidTerm.Exam.service;

import com.MidTerm.Exam.model.Product;
import com.MidTerm.Exam.dto.ProductDTO;
import com.MidTerm.Exam.exception.ApiExceptionHandler;
import com.MidTerm.Exam.model.Product;
import com.MidTerm.Exam.repository.ProductRepository;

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
        newProduct.setName(productDTO.getName());
        newProduct.setDescription(productDTO.getDescription());
        newProduct.setStock(productDTO.getStock());
        newProduct.setUnit(productDTO.getUnit());
        newProduct.setPrice(productDTO.getPrice());
        return repository.save(newProduct);
    }

    public Product updateProduct(Product product, ProductDTO productDTO){
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setStock(productDTO.getStock());
        product.setUnit(productDTO.getUnit());
        product.setPrice(productDTO.getPrice());
        return repository.save(product);
    }

    public void deleteProduct(int id){
        repository.deleteById(id);
    }
}
