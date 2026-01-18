public class febonacy {
    public static void main(String args[]){
        int num1=0,num2=1,num3,i=1;
        System.out.println(num2);
        do{
            num3=num1+num2;
            num1=num2;
            num2=num3;
            System.out.println(num3);
            
        }while(i++<10);
    }
}
