// class Vehicle {
//     String model;
//     int year;

//     Vehicle(String model, int year) {
//         this.model = model;
//         this.year = year;
//     }
// }

// class Car extends Vehicle {
//     int numDoors;
//     String fuelType;

//     Car(String model, int year, int numDoors, String fuelType) {
//         super(model, year);
//         this.numDoors = numDoors;
//         this.fuelType = fuelType;
//     }

//     void display() {
//         System.out.println(model + " (" + year + "), " + numDoors + " doors, " + fuelType);
//     }
// }

// public class VehicleTest {
//     public static void main(String[] args) {
//         Car car = new Car("Tesla", 2022, 4, "Electric");
//         car.display();
//     }
// }

// interface Animal{
//     void sound();
// }class Dog implements Animal{
//     public void  sound(){
//         System.out.println("Bark");
//     }
// }class Cat implements Animal{
//     public void sound(){
//         System.out.println("meow");
//     }
// } public class VehicleTest{
//     public static void main(String[] args) {
//         Animal a1=new Dog();
//         Animal a2= new Cat();

//         a1.sound();
//         a2.sound();
//     }
// }

abstract class shape{
    abstract void draw();
}class circle extends shape{
    public void draw(){
        System.out.println("drawing circle");
    }
}public class  VehicleTest{
    public static void main(String[] args) {
        shape s= new circle();
         s.draw();
    }
}