package Controller;

import entity.Product;
import service.ProductService;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductMethod {
    ProductService service = new ProductService();
    Scanner scanner = new Scanner(System.in);

    public void menu(){
        System.out.println("1.findAll");
        System.out.println("2.add");
        System.out.println("3.update");
        System.out.println("4.delete");
        System.out.println("5.find by name");
        System.out.println("6.exit");
        System.out.println("7.sort by price ascending");
        System.out.println("8.filter by price");
    }
    public void findAll() throws Exception {
        service.findAll().forEach(product -> System.out.println(product));
    }

    private int readRequiredInt(String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readRequiredString(String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }
            return input;
        }
    }

    public void add() throws Exception{
        int id = readRequiredInt("please enter the id");
        String name = readRequiredString("please enter the name");
        int price = readRequiredInt("please enter the price");
        service.add(new Product(id,name,price));
        System.out.println("done");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void update() throws  Exception{
        int id = readRequiredInt("please enter the id");
        String name = readRequiredString("please enter the name");
        int price = readRequiredInt("please enter the price");
        service.update(new Product(id,name,price));
        System.out.println("done");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void delete()throws Exception{
        int id = readRequiredInt("please enter the id");
        service.delete(id);
        System.out.println("done");
        service.findAll().forEach(product -> System.out.println(product));
    }
    public void findByName()throws Exception{
        String name = readRequiredString("please enter the name:");
        List<Product> products = service.findByName(name);
        if(!products.isEmpty()){
            System.out.println(products);
        }
        else{
            System.out.println("Can't not find that product ");
        }
    }
    public void sortByPriceAsc() throws Exception{
        service.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Product::getPrice))
                .forEach(product -> System.out.println(product));
    }

    public void filterByPrice() throws Exception {
        int minPrice = readRequiredInt("Enter minimum price:");
        int maxPrice = readRequiredInt("Enter maximum price:");
        service.findAll()
                .stream()
                .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                .forEach(product -> System.out.println(product));
    }
}
