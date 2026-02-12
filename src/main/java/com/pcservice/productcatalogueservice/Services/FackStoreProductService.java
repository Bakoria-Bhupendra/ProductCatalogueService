package com.pcservice.productcatalogueservice.Services;


import com.pcservice.productcatalogueservice.Models.Product;
import com.pcservice.productcatalogueservice.dtos.FackStoreProductDTO;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service // Annotated for automatic detection and registration as a Spring service component
public class FackStoreProductService implements IProductService{

    //Auto wiring RestTemplate to enable HTTP requests to external APIs
    private RestTemplate restTemplate;

    public FackStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getProductById(Long id) {
        /* FackStoreProductDTO fackStoreProductDTO = restTemplate.getForObject("https://fakestoreapi.com/products/{id}", FackStoreProductDTO.class, id);
        return fackStoreProductDTO.from(fackStoreProductDTO); */

        /* Handling the response entity that gives real output and null pointer exception */

        ResponseEntity<FackStoreProductDTO> fackStoreProductDTOResponseEntity = restTemplate.getForEntity("https://fakestoreapi.com/products/{id}", FackStoreProductDTO.class, id);

        if (fackStoreProductDTOResponseEntity.hasBody() &&
        fackStoreProductDTOResponseEntity.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return fackStoreProductDTOResponseEntity.getBody().from(fackStoreProductDTOResponseEntity.getBody());
        }
        return null;

    }

    @Override
    public List<Product> getAllProducts() {
        return null;
    }

    @Override
    public Product createProduct(Product input) {
        return null;
    }
}
