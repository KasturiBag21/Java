public class Employee {
    String Name;
    int YearOfJoining;
    String Address; 
    
    Employee(String Name,int YearOfJoining,String Address){
        this.Name = Name;
        this.YearOfJoining = YearOfJoining;
        this.Address= Address;
    }
    void display(){
        System.out.println(Name + "\t" + YearOfJoining + "\t\t" + Address);
    }
    public static void main(String[]a){
        Employee e1 = new Employee("Ujwal",2024,"BBS");
        Employee e2 = new Employee("Ravi",2023,"KUR");

        System.out.println("Name\tYearOfJoining\tAddress");
        e1.display();
        e2.display(); 
    }
}
