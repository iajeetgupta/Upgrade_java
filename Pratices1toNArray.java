public class Pratices1toNArray {

    public static void PrintOfArray0toN(int n){
        // int arr[] = new int[n];
        // for(int i = 0; i<length-1; i++){
        //     arr[i]= i;
        // }

        // // for(int i:arr){
        // //     System.out.print(" "+ i);
        // // }
        //  for(int j = 0; j<length-1; j++){
        //     System.out.println(" "+j);
        // }


    }

    public static int arrayOfSum(int arr[]){
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            sum = sum + arr[i];
        }
        return sum;

    }
    public static void main(String args[]){
        int arr[] = {4,4,6,7,8};
        System.out.print("Sum of element is : " +arrayOfSum(arr));
        
    }
}

//
