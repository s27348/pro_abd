package com.example.inz.controllers;

import com.example.inz.DTOs.ProductDTOs.*;
import com.example.inz.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService productService)
    {
        this.service = productService;
    }
    @GetMapping
    public List<ProductDTO> getAllProducts()
    {
        return service.getAllProducts();
    }

    @GetMapping("/get/{id}")
    public ProductDTO getProduct(@PathVariable Integer id)
    {
        return  service.getOneProduct(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer id)
    {
        try {
            service.deleteProduct(id);
            return ResponseEntity.ok("Product has been deleted from database");
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().body("Error: "+ e.getMessage());
        }
    }

    @PostMapping("/add")
    public ResponseEntity<String> addProduct(@RequestBody ProductDTO productDTO) {
        try {
            service.addNewProduct(productDTO);
            return ResponseEntity.ok("New product has been added");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: "+e.getMessage());
        }
    }

    @PutMapping("/edit")
    public ResponseEntity<String> editProduct(@RequestBody ProductDTO productDTO)
    {
        try{
            service.updateProduct(productDTO);
            return ResponseEntity.ok("Product has been updated");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
