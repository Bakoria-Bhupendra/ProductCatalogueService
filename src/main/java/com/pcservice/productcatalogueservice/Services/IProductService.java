package com.pcservice.productcatalogueservice.Services;


//This interface used to communicate between controller and fackstore service, and also used to implement the real service in the future
//This is an loose coupling design, which means that the controller is not tightly coupled with the service implementation, and we can easily change the service implementation without changing the controller code
import com.pcservice.productcatalogueservice.Models.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);

    List<Product> getAllProducts();

    Product createProduct(Product input);
}
