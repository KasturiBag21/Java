interface Cart {
    int speed=80;
    void run();
}
interface Car extends Cart{
    void stop();
    void boost();
}
class Toyota implements Car{
    public void run(){
        System.out.println("Toyota is at speed:" + speed + "km/h");
    }
    public void stop(){
        System.out.println("Toyota is stopped");
    }
    public void boost(){
        System.out.println("Toyota is boosted");
    }
public static void main(String[]args){
        Toyota myCar=new Toyota();
        myCar.run();
        myCar.stop();
        myCar.boost();
    }
}
