public class main {
    public static void main(String[]args){
        // 1)int a=2,b=3;
        // System.out.println(a+"+"+b+"="+(a+b));
        // System.out.println(a+"-"+b+"="+(a-b));
        // System.out.println(a+"*"+b+"="+(a*b));

        //2) System.out.println("It is \"core java \"Session");

        //3)double  a=21.1,b=32.8;
        // System.out.println("Sum="+(a+b));

        //4)int a=2,b=5,c=3;
        // double average = (a+b+c)/3.0;
        // System.out.println("Average"+average);

        //5)
        int dd=42,dv=6;
        int q=dd/dv;
        int r=dd%dv;
        System.out.println("Quotient="+q+", Remainder="+r);
            
        // 6)int N=2;
        // int sum=(N*(N+1))/2;
        // System.out.println("Sum of first "+ N+" Numbers = "+sum);

        // 7)int N=45;
        // int Last= N%10;
        // int remove=N/10;
        // System.out.println("Display the last digit = "+Last+"\nRemove the last digit = "+remove);

        //8) int a=2;
        // int sq=a*a;
        // int cube=a*a*a;
        // System.out.println("square="+sq+",Cube="+cube);

        //int a=1,b=2;
        //9)int temp;
        // temp=a;
        // a=b;
        // b=temp;
        // System.out.println("a="+a+",b="+b);

        // 10)a=a+b;
        // b=a-b;
        // a=a-b;
        // System.out.println("a="+a+",b="+b);

        // 11)double basic=23000;
        // double hra=0.12*basic;
        // double da=0.5*basic;
        // double ta=0.5*basic;
        // double pf=0.7*basic;
        // double esi=0.3*basic;
        // double total=(basic+hra+da+ta+pf+esi);
        // System.out.println(total);

        // 12)double radius=10.2;
        // double area=Math.PI*radius*radius;
        // System.out.println(area);

        //13) double bill=20000.00;
        // double discount=0.20;
        // double final_amt = bill - (bill * discount);
        // System.out.println("find the amount after 20% discount:"+final_amt);

        // 14)double bill=500.0;
        // double disc = 0;
        // if(bill>300){
        //     disc=bill*0.02;
        // }else{
        //     System.out.println("invalid amount");
        // }double final_amt=bill-disc;
        // System.out.println("final amount:"+final_amt);

        // 15)int age=2;
        // if(age>=18){
        //     System.out.println("can vote");
        // }else{
        //     System.out.println("not eligible");
        // }

        // 16)int n=2351634;
        // if(n%2==0){
        //     System.out.println("even");
        // }else{
        //     System.out.println("odd");
        // }

        // 17)int n=153246;
        // if(n>0){
        //     if(n%2==0){
        //             System.out.println("positive,even");
        //         }else{
        //             System.out.println("postive,odd");
        //         }
        // }else{System.out.println("not positive");
        //   }

        //SCANNER CLASS

       //Scanner sc=new Scanner(System.in);
        // 1)System.out.println("enter your name:");
        // String n=sc.nextLine();
        // System.out.println("hello "+n+" how are uh");

        // 2)System.out.println("enter the numbers:");
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // System.out.println("Sum:"+(a+b));

        // 3)System.out.println("Enter the charater:");
        // char ch=sc.next().charAt(0);
        // if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')){
        //     System.out.println("is alphabet");
        // }else{
        //     System.out.println("not an alphabet");
        // }

        //4) System.out.println("enter the details:");
        // System.out.println("enter id:");
        // int id=sc.nextInt();
        // sc.nextLine();
        // System.out.println("enter name:");
        // String name =sc.nextLine();
        // System.out.println("enter salary:");
        // double salary=sc.nextDouble();
        // System.out.println("details entered:"+id+","+name+","+salary);

        // import java.util.Scanner

        // // 1. Medical Bill Discount
        // System.out.println("Enter customer type (member/non-member): ");
        // String customer = sc.next();
        // System.out.println("Enter medical bill amount: ");
        // double bill = sc.nextDouble();

        // if (customer.equals("member")) {
        //     if (bill >= 1500) {
        //         bill = bill - bill * 0.1;
        //         System.out.println("Pay: " + bill);
        //     }
        // }

        // // 2. Online Purchase Discount
        // System.out.println("\nEnter customer type for online purchase (first-time/regular): ");
        // String onlineCustomer = sc.next();
        // System.out.println("Enter total amount: ");
        // double total = sc.nextDouble();

        // if (onlineCustomer.equals("first-time")) {
        //     if (total >= 500) {
        //         total = total - total * 0.05;
        //         System.out.println("Pay: " + total);
        //     }
        // }

        // // 3. Blood Donation Eligibility
        // System.out.println("\nEnter your weight to check blood donation eligibility: ");
        // double wt = sc.nextDouble();

        // if (wt >= 55 && wt <= 90) {
        //     System.out.println("Can donate");
        // } else {
        //     System.out.println("Can't donate");
        // }

        // // 4. Check Vowel or Not
        // System.out.println("\nEnter a character to check if it is a vowel: ");
        // char ch = sc.next().charAt(0);

        // if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
        //     System.out.println("Vowel");
        // } else {
        //     System.out.println("Not a vowel");
        // }

        // sc.close();
    


        
    }
}