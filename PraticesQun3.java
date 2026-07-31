public class PraticesQun3 {

    //For Loop functions ---------

    // Print numbers from 1 to N.
    public static void printNum1toN(int n){
        for(int i=1; i<=n; i++){
            System.out.print(" "+i);
        }
    }

    // Print numbers from N to 1.
    public static void printNumNto1(int n){
        for(int i=n; i>=1; i--){
            System.out.print(" "+i);
        }
    }

    // Print even numbers from 1 to N.
    public static void printEvenNum1toN(int n){
        for(int i=1; i<=n; i++){
            if(i%2==0){
                System.out.print(" "+i);
            }
        }
    }

    // Print odd numbers from 1 to N.
    public static void printOddNum1toN(int n){
        for(int i=1; i<=n; i++){
            if(i%2!=0){
                System.out.print(" "+i);
            }
        }
    }
    
    // Find the sum of the first N natural numbers.
    public static void printFirstNaturalNum(int n){
        int sum = 0;
        for(int i=1; i<=n; i++){
            sum = sum + i;
        }
        System.out.println("Sum of first " + n + " natural numbers is : " + sum);
    }
    // Find the factorial of a number.
    public static void printFactorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = fact * i;
        }
        System.out.println("Factorial of " + n + " is : " + fact);
    }

    // Print the multiplication table of a number.
    public static void printMultiplicationTable(int n){
        for(int i=1; i<=10; i++){
            System.out.println(n + " x " + i + " = " + (n*i));
        }
    }

    // Reverse a number.
    public static void reverseNumber(int n){
        int rev = 0;
        while(n>0){
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        System.out.println("Reverse of the number is : " + rev);
    }

    // Count the digits in a number.
    public static void countDigits(int n){
        int count = 0;
        while(n>0){
            n = n / 10;
            count++;
        }
        System.out.println("Number of digits is : " + count);
    }

    // Find the sum of digits of a number.
    public static void sumOfDigits(int n){
        int sum = 0;
        while(n>0){
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }
        System.out.println("Sum of digits is : " + sum);
    }

    public static void main(String[] args) {
        // printNum1toN(12);
        // printNumNto1(12);
        // printEvenNum1toN(20);
        // printOddNum1toN(24);
        // printFirstNaturalNum(10);

    }
}
