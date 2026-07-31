import java.util.Scanner;
public class Pratices {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array : ");
        int n = sc.nextInt();

        System.out.println("enter the element of array : ");
        int arr[]= new int[n];

        for(int i = 0; i<=n-1; i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Below is given Array : ");
    
        for(int j = 0; j<=n-1; j++){
            System.out.print(" " +arr[j]);
        }


    }
    
}
