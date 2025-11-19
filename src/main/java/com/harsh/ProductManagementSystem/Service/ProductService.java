package com.harsh.ProductManagementSystem.Service;

import com.harsh.ProductManagementSystem.Entity.Product;
import com.harsh.ProductManagementSystem.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    //Inserting the Product
    public Product addProduct(Product p) {
        Product p1 = repo.save(p);
        return p1;
    }

    // Reading all product Data
    public List<Product> getAllProduct() {
        return repo.findAll();
    }

    //Reading one Product by it's id
    public Optional<Product> getOneProduct(int pId) {
        Optional<Product> byId = repo.findById(pId);
        return byId;
    }

    //Deleting Product by it's Id
    public void deleteProduct(int pId) {
        repo.deleteById(pId);
    }

    //Updating the Product
    //Step-1-> Check if the product is avaliable in the DB or not
    //Step-2-> if avaliable get the old product and update the old product value with new product value and
    //         save to the database
    // Step-3 -> if product with the given id is not present then throw execption
    public Product updateProduct(int pId, Product newProduct) {
        Optional<Product> temp = repo.findById(pId);

        if (temp.isPresent()) {
            Product oldProduct = temp.get();
            oldProduct.setpName(newProduct.getpName());
            oldProduct.setpPrice(newProduct.getpPrice());
            oldProduct.setpQuantity(newProduct.getpQuantity());

            Product saved = repo.save(oldProduct);

            return saved;

        }
        else{
            throw new RuntimeException("Product not found");
        }
    }


}
