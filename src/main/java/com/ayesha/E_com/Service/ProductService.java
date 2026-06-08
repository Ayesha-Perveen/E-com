package com.ayesha.E_com.Service;

import com.ayesha.E_com.Model.Product;
import com.ayesha.E_com.Repository.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService
{
    private ProductRepo repo;
    public List<Product> getAllProducts()
    {
        return repo.findAll();
    }

    public Product addProduct(Product pdt)
    {
        repo.save(pdt);
        return pdt;
    }
}
