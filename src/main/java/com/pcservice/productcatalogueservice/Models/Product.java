package com.pcservice.productcatalogueservice.Models;

import com.pcservice.productcatalogueservice.dtos.CatagoryDTO;
import com.pcservice.productcatalogueservice.dtos.ProductDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel {

    private String name;
    private String description;
    private Double price;
    private String URL;
    private Catagory category;

    public ProductDTO from(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(this.getId());
        productDTO.setName(this.getName());
        productDTO.setDescription(this.getDescription());
        productDTO.setPrice(this.getPrice());
        productDTO.setImageURL(this.getURL());
        if (this.getCategory() != null) {
            CatagoryDTO catagoryDTO = new CatagoryDTO();
            catagoryDTO.setId(this.getCategory().getId());
            catagoryDTO.setName(this.getCategory().getName());
            catagoryDTO.setDescription(this.getCategory().getDescription());
            productDTO.setCatagory(catagoryDTO);;
        }

        return productDTO;

    }
}
