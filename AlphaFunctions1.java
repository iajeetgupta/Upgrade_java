public class AlphaFunctions1 {

    // Factorial Function
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact; // factorial of n
    }

    //Binomial Coefficient-------
    
    public static int binCoeff(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n-r);
        
        int binCoeff = fact_n / (fact_r * fact_nmr);
        return binCoeff;
    }

    //Function Overloading using parameters-----------(notes - only used in different parameteer but not same)

    //func to calc sum of 2 num
    public static int sum(int a, int b){
        return a + b;
    }
    //func to calc sum of 3 num
    public static int sum(int a, int b, int c){ 
        return a + b + c;
    }

    //Function Overloading using Data Types ------------
    //func to calc int sum1
    public static int  sum1(int a, int b){
        return a+b;
    }
    //func to calc float num
    public static float sum1(float a, float b, float c){
        return a+b+c;
    }

    //Check if a number is Prime or Not------
    public static boolean isPrime(int n){
        //corner cases
        //2
        if(n==2){
            return true;
        }
        for(int i = 2; i<=n-1; i++){
            if(n%i==0){ //completely dividing
                return false;
            }
        }
        return true;
    }

    //Optimized prime loop ------- ---
    public static boolean isPrimes(int n){
        if(n == 2){
            return true;
        }
        for(int i = 2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                return false; 
            }
        }
        return true;
    }

    //Print all prime in a range -------
    public static void isPrimeInRange(int n){
        for(int i = 2; i <= n; i++){
            if(isPrime(i)){
                System.out.print(" "+i);
            }
        }
    }

    //print Binary to decimal num ---------
    public static void binToDec(int binNum ){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;
        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2, pow));

            pow++;
            binNum =binNum/10;
            
        }
        System.out.println("decimal of " + myNum + " = " + decNum);
    }

    // Print decimal to binary num -------------------

    public static void decToBin(int decNum){
        int myNum = decNum;
        int pow = 0;
        int binNum = 0;
        while(decNum>0){
            int rem = decNum % 2;
            binNum = binNum + (rem * (int)Math.pow(10, pow));
            pow ++;
            decNum = decNum/2;
        }
        System.out.println("Binary form of " + myNum + " = " +binNum );

    }

    public static void main(String[] args) {
        // System.out.println(factorial(5));
        // System.out.println(binCoeff(5, 2));
        // System.out.println(sum(5, 6));
        // System.out.println(sum(5,6,8));
        // System.out.println(sum1(4,8));
        // System.out.println(sum1(5.0f,5.2f,1.8f));
        // System.out.println(isPrime(6));
        // System.out.println(isPrimes(16));
        // isPrimeInRange(100);
        // binToDec(101);
        // decToBin(5);
          
        
        

    }

    
}
