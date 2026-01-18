public class objectCounter{
    static int count=0;
    objectCounter() {
        count++;
    }
     static void displaycount(){
        System.out.println("No.of object created :"+count);
    }
    public static void main(String[]args){
        objectCounter o1 = new objectCounter();
        objectCounter o2 = new objectCounter();
        objectCounter o3 = new objectCounter();
        displaycount();
    }
}
