class Bank {
    int accNo;
    double balance;

    static double rate = 6;

    Bank(int a, double b) {
        accNo = a;
        balance = b;
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }

    static void interest(double b) {
        System.out.println("Interest: " + (b * rate / 100));
    }
}

public class Static2 {
    public static void main(String[] args) {

        Bank b1 = new Bank(101, 10000);
        Bank b2 = new Bank(102, 20000);

        b1.display();
        Bank.interest(b1.balance);

        b2.display();
        Bank.interest(b2.balance);

        Bank.rate = 8;

        System.out.println("New Rate: " + Bank.rate);

        Bank.interest(b1.balance);
        Bank.interest(b2.balance);
    }
}