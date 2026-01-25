package com.pcservice.productcatalogueservice.Controllers;

import com.pcservice.productcatalogueservice.dtos.ProductRequestDTO;
import com.pcservice.productcatalogueservice.dtos.ProductResponseDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Annotation for Springboot handling inversion of control

public class ProductController {
    /*
    1. Create product (/products) POST
    2. Get product by id (/products/{id}) GET
    3. Get all products (/products) GET
     */

    @PostMapping("/products") //Mapping Spring boot automatically with endpoints
    ProductResponseDTO createProduct(@RequestBody ProductRequestDTO product) { // @RequestBody to map the request body to the ProductRequestDTO object
         ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        return productResponseDTO;
    }

    @GetMapping("/products/{id}")
    ProductResponseDTO getProductById(@PathVariable("id") Long id) { // @PathVariable to map the id from the URL to the method parameter
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        return productResponseDTO;
    }


    @GetMapping("/products")
    List<ProductResponseDTO> getAllProducts() {
        List<ProductResponseDTO> products = null;
        return products;
    }

    /*
    @GetMapping("/products")
    String getAllProducts() {
        return "List of products";
    }
    */


}
