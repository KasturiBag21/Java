// class Java_training{
//     public static void main(String[] args) {
//         Student s=new Student("Ronit","BBA",90000);
//         System.out.print(s);
//     }
// }
// class Student{
//     private String name,course;
    
//     private double fee;
//     public Student(String name,String course,double fee){
//         this.name=name;
//         this.course=course;
//         this.fee=fee;
//     }
//     public String toString(){
//         return this.name+"," + this.course + ","+ this.fee;
//     }
// }

// public class Java_training{
//     public static void main(String[] args) {
//         Employee obj=new Employee(101,"Amar",35000);
//         System.out.println(obj);
//     }
// }
// class Employee{
//     private int id;
//     private String name;
//     private double salary;
//     public Employee(int id,String name,double salary){
//         this.id=id;
//         this.name=name;
//         this.salary=salary;
//     }
//     public String toString(){
//         return this.id+","+this.name+","+this.salary;
//     }
// }


// class parent{
//     int a,b;
//     parent(int a,int b){
//         this.a=a;
//         this.b=b;
//     }
// }
// class Child extends parent{
//     int c,d;
//     Child(int a,int b,int c,int d){
//         super(a,b);
//         this.c=c;
//         this.d=d;
//     }
//     void details(){
//         System.out.print(super.a+","+super.b+","+this.c+","+this.d);
//     }
// }
// public class Java_training {
//     public static void main(String[] args) {
//         Child obj=new Child(10,20,30,40);
//         obj.details();
//     }
// }



// import java.util.Scanner;
// class Code {
// private int num;
// private String name;
// private double Salary;
// private char gender;
// public void setNum(int num){
//     this.num=num;
// }
// public void setName (String name){
//     this.name=name;
// }
// public void setSalary(double salary){
//     this.Salary=salary;
// }
// public void setgender(char Gender){
//     this.gender=Gender;
// }
// public int getNum(){
//     return this.num;
// }
// public String getName(){
//     return this.name;
// }
// public Double  getsalary(){
//     return this.Salary;
// }
// public char getgender(){
//     return this.gender;
// }
// }

// class Java_training{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter deatils:");
//         int num=sc.nextInt();
//         String name =sc.next();
//         double salary=sc.nextDouble();
//         char gender=sc.next().charAt(0);
//         Code c=new Code();
//         c.setNum(num);
//         c.setName(name);
//         c.setSalary(salary);
//         c.setgender(gender);
//         System.out.println("Details:"+c.getNum()+","+c.getName()+","+c.getsalary()+","+c.getgender());
//         sc.close();
//     }
    
// }


// class Course{
//     private String name;
//     private int duration;
//     public Course(String name,int duration){
//         this.name=name;
//         this.duration=duration;
//     }public String toString(){
//         return this.name+","+this.duration;
//     }
// }
// class Student{
//     private int id ;
//     private String name , qualification;
//     private Course course;
//     public Student(int id,String name , String qualification, Course course){
//         this.id=id;
//         this.name=name;
//         this.qualification=qualification;
//         this.course=course;

//     }public String toString(){
//         return this.id+","+this.name+","+this.qualification+","+this. course;

//     }
// } public class Java_training{
//     public static void main(String[]args){
//         Course c = new Course("OOP",1);
//         Student s= new Student(101,"kasturi","Graduate",c);
//         System.out.println(s);
//     }
// }


// import java.util.Scanner;
// import java.util.InputMismatchException;

// public class Java_training {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         try{
//         System.out.println("Enter 2 nums:");
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int c=a+b;
//         System.out.println("Result:"+c);
//     }
//     catch(InputMismatchException e){
//         System.out.println("Exception:invalid input given");
//     }catch(ArithmeticException e1){
//         System.out.println("Exception: Cannot divide by zero");
//     }
//         }
//     }


// class InvalidAgeException extends Exception {
//     public InvalidAgeException(String msg) {
//         super(msg);
//     }
// }

// public class Java_training {
//     public static void main(String[] args) {
//         int age = 105;
//         try {
//             if (age < 1 || age > 100)
//                 throw new InvalidAgeException("Invalid Age: " + age);
//             else
//                 System.out.println("Valid Age: " + age);
//         } catch (InvalidAgeException e) {
//             System.out.println(e.getMessage());
//         }
//     }
// }

// class Shared {
//     synchronized void methodA(Shared s) {
//         System.out.println(Thread.currentThread().getName() + " is executing methodA");
//         s.methodB();
//     }

//     synchronized void methodB() {
//         System.out.println(Thread.currentThread().getName() + " is executing methodB");
//     }
// }

// public class Java_training {
//     public static void main(String[] args) {
//         Shared s1 = new Shared();
//         Shared s2 = new Shared();

//         Thread t1 = new Thread(() -> s1.methodA(s2), "Thread-1");
//         Thread t2 = new Thread(() -> s2.methodA(s1), "Thread-2");

//         t1.start();
//         t2.start();
//     }
// }
