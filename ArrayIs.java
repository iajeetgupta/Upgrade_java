public class ArrayIs {
    public static void main(String[] args) {
        int arr[] = {2,4,5,3,7,8,5};
        System.out.println("Length of this array : " + arr.length);
        System.out.println("First element : " + arr[0]);
        System.out.println("Last element : " +arr[arr.length-1]);

        for(int i = 0; i<=arr.length-1; i++){
            System.out.print(" " + arr[i]);
        }
       
        
    }
    
}
