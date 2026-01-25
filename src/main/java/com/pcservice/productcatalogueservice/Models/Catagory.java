package com.pcservice.productcatalogueservice.Models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class Catagory extends BaseModel {

    private String name;
    private String description;
    private List<Product> products;
}
