package com.pcservice.productcatalogueservice.dtos;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.pcservice.productcatalogueservice.Models.Catagory;
import com.pcservice.productcatalogueservice.Models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class FackStoreProductDTO {
    private Long id;
    private String title;
    private String description;
    private double price;
    private String catagory;
    private String imageURL;

    public Product from(FackStoreProductDTO fackStoreProductDTO) {
        Product product = new Product();
        product.setId(fackStoreProductDTO.getId());
        product.setName(fackStoreProductDTO.getTitle());
        product.setDescription(fackStoreProductDTO.getDescription());
        product.setPrice(fackStoreProductDTO.getPrice());
        product.setURL(fackStoreProductDTO.getImageURL());
        Catagory catagory = new Catagory();
        catagory.setName(fackStoreProductDTO.getCatagory());
        product.setCategory(catagory);
        return product;
    };

}
