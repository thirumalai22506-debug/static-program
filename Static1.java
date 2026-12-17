class Student {
    int id;
    String name;

    static int count = 0;

    Student(int i, String n) {
        id = i;
        name = n;
        count++;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    static void total() {
        System.out.println("Total Students: " + count);
    }
}

public class Static1 {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Thirumalai");
        Student s2 = new Student(102, "Vineesh");
        Student s3 = new Student(103, "Ranjith");
        Student s4 = new Student(104, "Balaji");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.total();
    }
}