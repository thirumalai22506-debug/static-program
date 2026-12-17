class Product {
    int id;
    String name;
    double price;

    static double tax = 18;

    Product(int i, String n, double p) {
        id = i;
        name = n;
        price = p;
    }

    static double calculate(double p) {
        return p + (p * tax / 100);
    }
}

public class Static10 {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);

        System.out.println("Tax: " + Product.tax + "%");
        System.out.println("Laptop: " + Product.calculate(p1.price));
        System.out.println("Mobile: " + Product.calculate(p2.price));

        Product.tax = 10;

        System.out.println("New Tax: " + Product.tax + "%");
        System.out.println("Laptop: " + Product.calculate(p1.price));
        System.out.println("Mobile: " + Product.calculate(p2.price));
    }
}