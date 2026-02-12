package com.pcservice.productcatalogueservice.Controllers;

import com.pcservice.productcatalogueservice.Models.Product;
import com.pcservice.productcatalogueservice.Services.IProductService;
import com.pcservice.productcatalogueservice.dtos.ProductDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Annotation for Springboot handling inversion of control

public class ProductController {
    /*
    1. Create product (/products) POST
    2. Get product by id (/products/{id}) GET
    3. Get all products (/products) GET
     */

    IProductService productService;

    //Constructor injection for the service, which means that the service will be injected into the controller when the controller is created, and we can use the service in the controller methods

    public ProductController(IProductService productService) {
        this.productService = productService;
    }



    @PostMapping("/products") //Mapping Spring boot automatically with endpoints
    ProductDTO createProduct(@RequestBody ProductDTO product) { // @RequestBody to map the request body to the ProductRequestDTO object
         ProductDTO productResponseDTO = new ProductDTO();
        return productResponseDTO;
    }

    @GetMapping("/products/{id}")
    ResponseEntity<ProductDTO>  getProductById(@PathVariable("id") Long id) { // @PathVariable to map the id from the URL to the method parameter
        if (id < 1) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        ProductDTO productResponseDTO = new ProductDTO();
        Product product = productService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ProductDTO productDTO =  product.from(product);
        return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }


    @GetMapping("/products")
    List<ProductDTO> getAllProducts() {
        List<ProductDTO> products = null;
        return products;
    }

    /*
    @GetMapping("/products")
    String getAllProducts() {
        return "List of products";
    }
    */


}
