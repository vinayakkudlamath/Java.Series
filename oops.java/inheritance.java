
//Multilevel Inheritance
/* class VTU{
int external_marks=45;

}

class college extends VTU{
    int internal_marks=45;
}
class student extends college{
int test_marks=45;
}
public class inhertance{
    public static void main(String[] args){
        student s=new student();
        int total_marks=s.external_marks+s.internal_marks+s.test_marks;
        char grade;
        if(total_marks>=90){
            grade='A';
        }
        else if(total_marks>=80){
            grade='B';
        }
        else if(total_marks>=70){
            grade='C';
        }
        else if(total_marks>=60){
            grade='D';
        }
        else{
            grade='F';
        }

        System.out.println("Total marks: " + total_marks);
        System.out.println("Grade: " + grade);
    }
}


 */


//Hierarchical Inheritance
class cars{
   /*  cars(){
        System.out.println("This is a car");
    } */
}
/* class BMW extends cars{
    int price=200000;
}
class AUDi extends cars{
    int price=300000;
}
class BENZ extends cars{
    int price=400000;
}
public class inhertance{
    public static void main(String[] args){
        BMW b=new BMW();
        AUDi a=new AUDi();
        BENZ c=new BENZ();
        System.out.println("this is a BMW, price: " + b.price);
        System.out.println("this is an AUDi, price: " + a.price);
        System.out.println("this is a BENZ, price: " + c.price);
    }
} */
/* 
    interface Shape {
        double calculateArea();
        double calculatePerimeter(); 
    }

    class Circle implements Shape {
        double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }

        @Override
        public double calculatePerimeter() {
            return 2 * Math.PI * radius;
        }
    }

    class Rectangle implements Shape {
        double length, width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        public double calculateArea() {
            return length * width;
        }

        @Override
        public double calculatePerimeter() {
            return 2 * (length + width);
        }
    }

    public class face {
        public static void main(String[] args) {
            Shape circle = new Circle(5);
            System.out.println("Circle Area: " + circle.calculateArea());
            System.out.println("Circle Perimeter: " + circle.calculatePerimeter());

            Shape rectangle = new Rectangle(4, 6);
            System.out.println("Rectangle Area: " + rectangle.calculateArea());
            System.out.println("Rectangle Perimeter: " + rectangle.calculatePerimeter());
        }
    } */


        class Animal {

    void move() {
        System.out.println("Animal is moving.");
    }

    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Dog extends Animal {

    @Override 
    void move() {
        // move method from Base class is overridden in this method
        System.out.println("Dog is running.");
    }

    void bark() {
        System.out.println("Dog is barking.");
    }
}

public class inheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.move();  // Calls Dog's overridden version -> "Dog is running."
        d.eat();   // Inherited from Animal -> "Animal is eating."
        d.bark();  // Dog's own method -> "Dog is barking."
    }
}