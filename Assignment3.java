package Assignment3;

// Method Overloading
class Shapes {

    void area(int side) {
        System.out.println("Area of Square: " + (side * side));
    }

    void area(int length, int breadth) {
        System.out.println("Area of Rectangle: " + (length * breadth));
    }

    void area(double radius) {
        System.out.println("Area of Circle: " + (3.14 * radius * radius));
    }
}


// Method Overriding
class HillStations {

    void famousFor() {
        System.out.println("Hill station");
    }

    void famousFood() {
        System.out.println("Local food");
    }
}

class Manali extends HillStations {

    void famousFor() {
        System.out.println("Manali is famous for snow");
    }

    void famousFood() {
        System.out.println("Siddu");
    }
}


public class Assignment3 {
    public static void main(String[] args) {

        System.out.println("Method Overloading:");
        Shapes s = new Shapes();
        s.area(5);
        s.area(4, 6);
        s.area(3.5);

        System.out.println("\nMethod Overriding:");
        HillStations h = new Manali();
        h.famousFor();
        h.famousFood();
    }
}
