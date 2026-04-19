package Controller;

import java.util.Scanner;

class ProductController {
    public static void main(String[] args) throws Exception {
        ProductMethod method = new ProductMethod();
        Scanner scanner = new Scanner(System.in);
        while(true){
           method.menu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1 -> method.findAll();
                case 2 -> method.add();
                case 3 -> method.update();
                case 4 -> method.delete();
                case 5 -> method.findByName();
                case 6 -> { return; }
                case 7 -> method.sortByPriceAsc();
                case 8 -> method.filterByPrice();
            }
        }
    }
}
