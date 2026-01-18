public class frequency {
    public static void main(String args[]){
        int arr[]={1,2,4,6,7,6,2,1,5,4,7,2};
        int n = arr.length;
        boolean visited[]= new boolean[n];
        for(int i=0;i<n ; i++){
            if(visited[i]){
                continue;
            }
            int count=1;
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visited[i]=true;
                }
            }
           System.out.println(arr[i] + " " +count);   
        }

    }
}
