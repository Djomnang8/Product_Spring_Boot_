package com.example.service;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrdouctServiceImpl implements ProductService{
    private  final ProductRepository repository;

    public  PrdouctServiceImpl(ProductRepository repository){
        this.repository = repository;
    }

    @Override
    public Product create(Product product){
        repository.save(product);
        return product;
    }

    @Override
    public List<Product> getAllProduct(){
        return repository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Product> createAll(List<Product> products) {
        return repository.saveAll(products);
    }

    @Override
    public Product update(Long id, Product product) {
        return repository.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(product.getName());
                    existingProduct.setDescription(product.getDescription());
                    existingProduct.setPrix(product.getPrix());
                    return repository.save(existingProduct);
                }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

}
