class Vehicle {
    int number;
    String type;

    static int count = 0;

    Vehicle(int n, String t) {
        number = n;
        type = t;
        count++;
    }

    static void compare(Vehicle a, Vehicle b) {
        if (a.type.equals(b.type))
            System.out.println("Same Category");
        else
            System.out.println("Different Category");
    }
}

public class Static7 {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");

        System.out.println("Total Vehicles: " + Vehicle.count);

        Vehicle.compare(v1, v2);
        Vehicle.compare(v1, v3);
    }
}