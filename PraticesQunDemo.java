public class PraticesQunDemo {

    public static void printFactorial(int num){
        int fact = 1;
        for(int i = 1; i<=num; i++){
            fact = fact * i;
        }
        System.out.println("Factorial is : " + fact);
    }
    //indriceat way 1*2*3----
    public static void printFactorials(int num){
        int fact = 1;
        for(int i = num; i>=1; i--){
            fact = fact *i;
        }
        System.out.println(fact);
    }
    //drireact way 7*6*5*----
    public static void printFact(int num){
        int fact = num;
        for(int i = num-1; i>=1; i--){
            fact = fact * i;

        }
        System.out.println(fact);
    }
    //Count the digits in a number.
    public static void countTheDigit(int num){
        int count = 0;
        while (num>0) {
            num= num/10;
            count++;   
        }
        System.out.println(count);
    }  

    //sum of a digit.
    public static void sumOfDigit(int n){
        int sum = 0;
        while(n>0){
            int unit = n%10;
            n= n/10;
            sum = sum + unit;
            
        }
        System.out.println(" sum of digit : " + sum);
    }
    //Check the num is prime 
    public static boolean PrintPrineNum(int n){
        for(int i = 2; i<n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    ////Print a prime number 2 to N

    public static void PrintPrime1ToN(int n){
        for(int i = 2; i<n; i++){
            if(PrintPrineNum(i)){// is prime 
            // if(!PrintPrineNum(i)){//  is not prime , it's composite/
                System.out.println(i+ " is prime ");
            }
        }
    }

    //rerverse a number
    public static int reverseNum(int num){
        int rev = 0;
        while (num>0) {
            int unit = num%10;
            num= num/10;
            rev = rev * 10 + unit; //reverse of a unit formula
        }
        return rev;  
    }




    //567%10 = 7//567/10=56 // sum = 7 +0=7
    //56%10=6 // 56/10=5// sum = 7 + 6=13
    //5%10=5// 5/10=0 // sum = 13 + 5 =18
    public static void main(String[] args) {
        // printFactorial(7);
        // printFactorials(7);
        // printFact(5);
        // countTheDigit(102);
        // sumOfDigit(4756);
        // System.out.println(PrintPrineNum(53));
        // PrintPrime1ToN(100);
        System.out.println(reverseNum(854896));
        
    }
}
