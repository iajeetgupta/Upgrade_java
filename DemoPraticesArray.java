import java.util.Scanner;

public class DemoPraticesArray {
    public static void main(String[] args) {
        // int arr[]= {2,5,6,7,9,3};
        
		// System.out.println("Array of Length " + arr.length);
		// System.out.println("First element of array " + arr[0]);
		// System.out.println("last element of array " + arr[arr.length-1]);
		// System.out.print("Element of given array is : ");

		// for(int i = 0; i<=arr.length-1; i++){
		//     System.out.print(" " + arr[i]);
		// }
        // for(int i:arr){
        //     System.out.print(" "+i);
        // }

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the given array of length : ");
        int n = sc.nextInt();
        
        System.out.print("Enter the given array of element : ");
        int arr[] = new int [n];
        
        for(int i = 0; i<= n-1; i++){
            arr[i]= sc.nextInt();
        }
        System.out.print("Below given the array : ");

        for(int i:arr){
            System.out.print(" "+i);
        }
    }
}
