public class ThreeByThreeArray {
    public static void main(String[] args) {
        // Defining a 3x3 array
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int min=0;

        // Printing the array
        System.out.println("3x3 Array:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr[i][j]<min){
                    min= arr[i][j];

                }
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
