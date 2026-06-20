package com.example.inz.services;

import com.example.inz.DTOs.ProductDTOs.*;
import com.example.inz.model.Product;
import com.example.inz.model.ProductCategory;
import com.example.inz.repository.ProductCategoryRepository;
import com.example.inz.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    private final ProductCategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, ProductCategoryRepository productCategoryRepository)
    {
        this.repository = productRepository;
        this.categoryRepository = productCategoryRepository;
    }


    public List<ProductDTO> getAllProducts()
    {
        List<ProductDTO> productDTOList = new ArrayList<>();
        Iterable<Product> products = repository.findAll();
        for(Product p : products)
        {
            ProductDTO dto = ProductDTO.builder()
                    .id(p.getId())
                    .name(p.getName())
                    .kcalPer100g(p.getKcalPer100g())
                    .protein(p.getProtein())
                    .fat(p.getFat())
                    .carbs(p.getCarbs())
                    .category(CategoryDTO.builder()
                            .id(p.getProductCategory().getId())
                            .categoryName(p.getProductCategory().getName())
                            .build())
                    .build();
            productDTOList.add(dto);
        }
        return productDTOList;
    }

    public ProductDTO getOneProduct(Integer id)
    {
        if(!repository.existsById(id))
        {
            throw new RuntimeException("Product with id: " + id + " does not exist");
        }

        Product product = repository.findById(id).get();
        ProductDTO productDTO = ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .category(CategoryDTO.builder()
                        .id(product.getProductCategory().getId())
                        .categoryName(product.getProductCategory().getName())
                        .build())
                .kcalPer100g(product.getKcalPer100g())
                .protein(product.getProtein())
                .fat(product.getFat())
                .carbs(product.getCarbs())
                .build();
        return productDTO;
    }

    @Transactional
    public void deleteProduct(Integer id)
    {
        if(!repository.existsById(id))
        {
            throw new RuntimeException("Product with id: " + id + " does not exist");
        }
        repository.deleteById(id);
    }

    @Transactional
    public void addNewProduct(ProductDTO dto)
    {
        if(repository.existsProductByName(dto.getName()))
        {
            throw new RuntimeException("This product already exist!");
        }

        ProductCategory category = categoryRepository.findById(dto.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category with id: "+dto.getCategory().getId()+" does not exist"));

        Product newProduct = Product.builder()
                .name(dto.getName())
                .productCategory(category)
                .protein(dto.getProtein())
                .carbs(dto.getCarbs())
                .fat(dto.getFat())
                .kcalPer100g(dto.getKcalPer100g())
                .build();
        repository.save(newProduct);
    }

    @Transactional
    public void updateProduct(ProductDTO dto)
    {
        Product updatedProduct = repository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Product with id: "+ dto.getId() +" does not exist"));
        ProductCategory category = categoryRepository.findById(dto.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category with id: "+dto.getCategory().getId()+" does not exist"));

        updatedProduct.setName(dto.getName());
        updatedProduct.setKcalPer100g(dto.getKcalPer100g());
        updatedProduct.setFat(dto.getFat());
        updatedProduct.setCarbs(dto.getCarbs());
        updatedProduct.setProtein(dto.getProtein());
        updatedProduct.setProductCategory(category);
        repository.save(updatedProduct);
    }
}
