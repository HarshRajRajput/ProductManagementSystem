package com.harsh.ProductManagementSystem.Controller;

import com.harsh.ProductManagementSystem.Entity.Product;
import com.harsh.ProductManagementSystem.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/MyProduct")
public class ProductController {

    @Autowired
    private ProductService service;

    //For inserting product
    @PostMapping("/product")
    public ResponseEntity<Product> saveData(@RequestBody Product p) {
        Product s = service.addProduct(p);
        return ResponseEntity.ok(s);
    }

    //For reading all product
    @GetMapping("/product")
    public List<Product> getAllProduct(){
        List<Product> allProduct = service.getAllProduct();
        return allProduct;
    }

    //For reading a specific product by it's Id
    @GetMapping("/product/{pId}")
    public Optional<Product> getOneProduct(@PathVariable int pId){
        Optional<Product> oneProduct = service.getOneProduct(pId);
        return oneProduct;
    }

    //For deleting a specific product by it's Id
    @DeleteMapping("/product/{pId}")
    public String deleteProduct(@PathVariable int pId){
        service.deleteProduct(pId);
        return "Deleted SuccessFully";
    }

    //For updating a specific product by it's Id
    @PutMapping("/product/{pId}")
    public Product updateProduct(@PathVariable int pId, @RequestBody Product newProduct){
        Product product = service.updateProduct(pId, newProduct);
        return product;
    }




}
