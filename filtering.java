import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Product {
    String name;
    double price;
    boolean inStock;

    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', price=$%.2f, inStock=%b}", name, price, inStock);
    }
}

public class filtering {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        products.add(new Product("Notebook",      12.99,  true));
        products.add(new Product("Headphones",   149.99,  true));
        products.add(new Product("USB Cable",      8.49,  true));
        products.add(new Product("Webcam",        89.00,  false));
        products.add(new Product("Mouse Pad",     15.00,  true));
        products.add(new Product("Keyboard",      75.50,  true));
        products.add(new Product("Sticky Notes",   4.99,  false));
        products.add(new Product("Desk Lamp",     45.00,  true));

        System.out.println("-----All Products");
        products.forEach(System.out::println);

        Predicate<Product> isAffordable = p -> p.price < 50.00 && p.inStock;

        products.removeIf(isAffordable.negate());

        System.out.println("\n-----Affordable & In-Stock Products (price < $50)");
        products.forEach(System.out::println);
    }
}
