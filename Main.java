class Shape {
    double area() {
        return 0;
    }
}

// Circle inherits Shape
class Circle extends Shape {
    double radius = 5;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

// Square inherits Shape
class Square extends Shape {
    double side = 4;

    @Override
    double area() {
        return side * side;
    }
}

// Triangle inherits Shape
class Triangle extends Shape {
    double base = 6;
    double height = 4;

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {

        // Polymorphism using parent class reference
        Shape s1 = new Circle();
        Shape s2 = new Square();
        Shape s3 = new Triangle();

        System.out.println("Circle Area: " + s1.area());
        System.out.println("Square Area: " + s2.area());
        System.out.println("Triangle Area: " + s3.area());
    }
}