public class InvoiceItem {
    // public static void main(String[]a){
    //     int id=230102008,quantity=10;
    //     double unitPrice=200.0;
    //     double totalPrice=quantity;
    //     System.out.println("ID:"+id);
    //     System.out.println("Unit Price:"+unitPrice);
    //     System.out.println("Quantity:"+quantity);
    //     System.out.println("Total Price: $"+totalPrice);
    // }
    int id,quantity;
    double unitPrice,totalPrice;
    String description;
    InvoiceItem(int i,int q,double p,String d){
        id=i;
        quantity=q;
        unitPrice=p;
        totalPrice=quantity*unitPrice;
        description=d;
    }
    public static void main(String[] args) {
        InvoiceItem item= new InvoiceItem(100,5,100.0,"Computer is black in colour.");

        System.out.println("ID:"+item.id);
        System.out.println("Unit Price:"+item.unitPrice);
        System.out.println("Quantity:"+item.quantity);
        System.out.println("Total Price: $"+item.totalPrice);
        System.out.println("Description:"+item.description);
    }
}
