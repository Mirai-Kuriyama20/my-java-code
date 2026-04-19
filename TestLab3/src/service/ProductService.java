package service;

import entity.Product;
import repository.ProductRepository;

import java.util.List;

public class ProductService {
    ProductRepository repo = new ProductRepository();
    public List<Product> findAll() throws Exception{
    return repo.findAll();
    }
    public List<Product> findById(int id) throws Exception{
        return repo.findById(id);
    }
    public void add(Product product) throws Exception{
        repo.addproduct(product);
    }
    public void update(Product product) throws Exception{
        repo.update(product);
    }
    public void delete(int id) throws Exception{
        repo.delete(id);
    }
    public List<Product> findByName(String name) throws Exception{
      return  repo.findByName(name);
    }
}
