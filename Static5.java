class Customer {
    String name;
    int products;

    static int total = 0;

    Customer(String n) {
        name = n;
        products = 0;
    }

    void add(int p) {
        products += p;
        total += p;
    }

    void display() {
        System.out.println(name + " " + products);
    }

    static void showTotal() {
        System.out.println("Total Products: " + total);
    }
}

public class Static5 {
    public static void main(String[] args) {

        Customer c1 = new Customer("Thirumalai");
        Customer c2 = new Customer("Arun");

        c1.add(2);
        c2.add(3);

        c1.display();
        c2.display();

        Customer.showTotal();
    }
}