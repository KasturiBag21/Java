interface Bank  {
    void displayBalance();
}
interface Deposit{
    void deposit(double amount);
}
interface Withdraw{
    void withdraw(double amount);
}

class Customer implements Bank,Deposit,Withdraw{
    private String name;
    private double balance;

    public Customer(String name,double before_balance){
        this.name=name;
        this.balance=before_balance;
    }

    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " +amount);
    }

    public void withdraw(double amount){
        if(amount <= balance){
            balance -= amount;
            System.out.println("Withdrawn: " +amount);
        }else{
            System.out.println("Invalid");
        }
    }
    public void displayBalance(){
        System.out.println("customer name: "+name);
        System.out.println("Current Balance: "+balance);
    }
}
public class banking{
    public static void main(String[] args) {
        Customer customer=new Customer("Kasturi bag",500000.30);
        customer.deposit(10000.2);
        customer.withdraw(49000);
        customer.displayBalance();

    }
}