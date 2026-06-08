package com.ayesha.E_com.Controller;


import com.ayesha.E_com.Model.Product;
import com.ayesha.E_com.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController
{

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public List<Product> getAllProducts()
    {
        return service.getAllProducts();
    }

    @PostMapping("/")
    public Product addProduct(@RequestBody Product pdt)
    {
        return service.addProduct(pdt);
    }
    
}
