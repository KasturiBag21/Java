public class Stock {
    public static void main(String[]a){
        int Stock[][]={{9,100},
                       {8,50},
                       {7,10},
                       {2,5}};
   
   System.out.println("Time\tStock value");
for(int i=0;i< Stock.length;i++){
    System.err.println(Stock[i][0]+((i>=1)?"pm":"am")+"\t" + Stock[i][1]);
}                 
}
    
}
