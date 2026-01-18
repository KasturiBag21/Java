import java.util.Scanner;
import java.util.*;
public class ImportDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        double number=sc.nextDouble();

        double sqrtValue=java.lang.Math.sqrt(number);
        System.out.println("Square root of "+ number + " is: "+ sqrtValue);

        sc.close();
    
    }
}
