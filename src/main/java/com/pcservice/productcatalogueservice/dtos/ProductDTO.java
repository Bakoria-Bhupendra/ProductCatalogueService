package com.pcservice.productcatalogueservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private double price;
    private CatagoryDTO catagory;
    private String imageURL;

}
