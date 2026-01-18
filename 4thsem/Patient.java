public class Patient {
    String name;
    int age;
    String disease;
    Patient(String name,int age, String disease){
        this.name= name;
        this.age=age;
        this.disease=disease;
    }
    void display(){
        System.out.println("Name: "+name + ", Age: "+age + ", Disease: "+disease);
    }
    public static void main(String[] args) {
        Patient p1= new Patient("Neha",20,"Cancer");
        Patient p2= new Patient("Aish",18,"Common Cold");
        Patient p3= new Patient("Nam",20,"Acidity");
        p1.display();
        p2.display();
        p3.display();

    }
}
