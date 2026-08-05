public class codingtest {
    //write a java function to print prime number 1 to N
    //write a java function to print t0 sum digit of a number
    //write a java program to sum all element of array
    
    
    public static boolean isPrime(int n){
        for(int i=2; i<n; i++){
            if(n%i==0){
                return false;
            }
        }
        
        return true;
    }
    
    public static void printPrime(int n){
        System.out.print("Prime number betweeen the given range is");
        for(int i=1; i<=n; i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }

    public static int PrintTosumdigit(int n){
        int sum =0;
       while(n>0){
        int digit = n %10;
        sum = sum + digit;
        n = n/10;
       }
       return sum;
    }


    public static void main(String[] args) {
        // PrintPrimeNum1toN(50);
        // System.out.println(PrintTosumdigit(5785));
        // int arr[]={5,6,8,4,6,3};
        // System.out.println(PrintPrimeNum1toN(15));
        // printPrime(50);
        
        

        
    }
}
