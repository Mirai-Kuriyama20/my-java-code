package controller;

import entity.Product;
import service.ProductService;

import java.util.List;
import java.util.Scanner;

public class ProductMethod {
    Scanner scanner = new Scanner(System.in);
    ProductService service = new ProductService();
    public void findAll() throws Exception {
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void findById() throws Exception{
        System.out.println("please enter the id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println(service.findById(id));
    }
    public void add() throws  Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("please enter the price");
        int price = scanner.nextInt();
        scanner.nextLine();
        service.add(new Product(id,name,price));
        System.out.println("product add");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void update() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("please enter the name");
        String name = scanner.nextLine();
        System.out.println("please enter the price");
        int price = scanner.nextInt();
        scanner.nextLine();
        service.update(new Product(id,name,price));
        System.out.println("done");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void delete() throws Exception{
        System.out.println("please enter the id");
        int id = scanner.nextInt();
        scanner.nextLine();
        service.delete(id);
        System.out.println("done");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void findByName() throws Exception{
        System.out.println("please enter the name");
        String name = scanner.nextLine();
       List<Product> products = service.findByName(name);
        System.out.println(products);
    }
}
