import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    String category;
    int price;

    Product(String name, String category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public String toString() {
        return name + " (" + price + ")";
    }
}

public class ProductAnalyzer {

    public static Map<String, List<Product>> analyze(List<Product> list) {

        return list.stream()
                .filter(p -> p.getPrice() > 1000)
                .sorted((a, b) -> b.getPrice() - a.getPrice())
                .collect(Collectors.groupingBy(Product::getCategory));
    }

    public static void main(String[] args) {

        List<Product> list = Arrays.asList(
                new Product("Гутал", "Хувцас", 1500),
                new Product("Цамц", "Хувцас", 1200),
                new Product("Харандаа", "Бичиг хэрэгсэл", 500)
        );

        Map<String, List<Product>> result = analyze(list);

        result.forEach((k, v) ->
                System.out.println(k + ": " + v));
    }
}