class Employee {
    int id;
    String name;
    double salary;

    static int idCount = 1001;
    static int count = 0;

    Employee(String n, double s) {
        id = idCount++;
        name = n;
        salary = s;
        count++;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }

    static void total() {
        System.out.println("Total Employees: " + count);
    }
}

public class Static3 {
    public static void main(String[] args) {

        Employee e1 = new Employee("Balaji", 20000);
        Employee e2 = new Employee("Vineesh", 25000);
        Employee e3 = new Employee("Ranjith", 30000);
        Employee e4 = new Employee("kumar", 22000);
        Employee e5 = new Employee("Arun", 28000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.total();
    }
}