class Consumer {
    int number;
    double units;

    static double rate = 5.50;

    Consumer(int n, double u) {
        number = n;
        units = u;
    }

    void display() {
        System.out.println(number + " " + units);
    }

    static void bill(double u) {
        System.out.println("Bill: " + (u * rate));
    }
}

public class Static6 {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        c1.display();
        Consumer.bill(c1.units);

        c2.display();
        Consumer.bill(c2.units);

        Consumer.rate = 6.50;

        System.out.println("New Rate: " + Consumer.rate);

        Consumer.bill(c1.units);
        Consumer.bill(c2.units);
    }
}