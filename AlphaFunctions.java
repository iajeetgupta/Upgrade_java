import java.util.Scanner;

public class AlphaFunctions {


    //Functions/Methods --> Block of code / Reusable

    public static int calculateSum(int a , int b){ //parameters or formal parameter.
        int sum = a + b;
        // System.out.println(sum);
        return sum;
    }
    public static void Swap(int a, int b){
        int temp =a;
        a=b;
        b=temp;
        System.out.println(" after swap a : "+a);
        System.out.println("after swap b : "+b);
    }

    // Find Product of a &b
    public static void multiply(int a, int b){
        int product = a*b;
        System.out.println("Multiply is : " +product);
    }
     public static int multiply1(int a, int b){
        int product = a*b;
        return product;
    }
    //Foctorial of a number, n (n!)
    public static void foctorial(int n){
        int f =1;
        for(int i =1; i<=n; i++){
            f = f *i;
            System.out.println(f);
        }
    }
    public static int factorials(int n){
        int fac = 1;
        for(int i = 1; i<= n; i ++){
            fac = fac * i;  
        }return fac;
    }


    
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // int sum =calculateSum(a, b); //arguments or actual parameters
        // System.out.println("Sum is : "+sum);
        // // calculateSum(5, 9); 

        //Java always calls by value(for exchange copy only)
        // Swap(5, 10);
        // multiply(5, 6);
        // int a =5;
        // int b =7;
        // int prod = multiply1(a,b);
        // System.out.println("a * b : "+prod);
        // foctorial(2);

        // int factorilas = factorials(4);
        // System.out.println(factorilas);
        // System.out.println(factorials(4));
       


        
    }

}
 

