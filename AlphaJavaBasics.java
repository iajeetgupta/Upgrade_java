import java.util.Scanner;
import java.util.*;

public class AlphaJavaBasics {
    public static void main(String[] args) {
        //This is called for class====================

        // System.out.println("Hello World");
        // System.out.print("Hello World\n"); 
         // PrintTheLargestOfTwo(1, 5);
        // EvenOrOdd(4);
        // CheckAdultOrTennagerChild(19);
         // IncomeOfCalculator(600000);
        //  LargestofThreeNum(5, 8, 6);

       // using by main method and write and print program---------

//Income of calculator in java 
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the Income : ");
        // int income=sc.nextInt();
        // int tex; 

        // if(income < 500000){
        //     tex = 0;
        // }
        // else if(income >= 500000 && income < 1000000){
        //     tex = (int) (income*0.2);
        // }else{
        //     tex = (int) (income*0.3);
        // }
        // System.out.println("your tex i  s: " + tex);

        //Ternary opertaor 
        // int num = 5;
        // String type = ((num%2)==0)? "Even" : "Odd";
        // System.out.println(type);

        //Check if a student will pass ot fail
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the marks : " );
        // int marks = sc.nextInt();
        //  if(marks>=33 && marks <33){
        //     System.out.println("Pass");
        //  }else{
        //     System.out.println("Fail");
        //  }

        //use ternary opertaor
        // int marks = 30;
        // String ReportCard = (marks>=33)? "Pass" : "Fail";
        // System.out.println(ReportCard);

        //Switch statement
    //    int number = 2;
    //    switch (number) {
    //     case 1:System.out.println("samosa");
    //         break;
    //     case 2: System.out.println("Burger");
    //         break;
    //     case 3:System.out.println("mango shake");
    //         break;
    //     default:System.out.println("we wake up");
    //         break;
    //    }

    //write a calculator in java program 
    
    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter a : ");
    // int a = sc.nextInt();
    // System.out.print("Enter b : ");
    // int b = sc.nextInt();
    // System.out.print("Entre Operator : ");
    // char opertaor = sc.next().charAt(0);
    // switch (opertaor) {
    //     case '+':System.out.println(a+b);
    //         break;
    //     case '-':System.out.println(a-b);
    //         break;
    //     case '*':System.out.println(a*b);
    //         break;
    //     case '/':System.out.println(a/b);
    //         break;
    //     case '%':System.out.println(a%b);
    //         break;
    //     default:System.out.println("Wrong operator");
    //         break;
    // }

    }  
//This  is predefinded for class--------------------

    public static void PrintTheLargestOfTwo(int a, int b){
        if(a>=b){
            System.out.println("A is grater");
        }else{
            System.out.println("B is grater");
        }
    }
     public static void EvenOrOdd(int a){
        if(a%2==0){
            System.out.println("Even");
        }
        else{
        System.out.println("Odd");
        }
     }

    public static void CheckAdultOrTennagerChild(int age){
        if(age >= 18){
            System.out.println("Adult");
        }else if(age >= 13 && age <18){
            System.out.println("Tennager");
        }else{
            System.out.println("Child");
        }
    }
    public static void IncomeOfCalculator(int income){
        int tex;
        if(income < 500000){
            tex = 0;
        }
        else if(income >= 500000 && income < 1000000){
            tex = (int) (income*0.2);
        }else{
            tex = (int) (income*0.3);
        }
        System.out.println("your tex is: " + tex);
    }

    public static void LargestofThreeNum(int a, int b, int c){
        if(a>=b && a>=c){
            System.out.println("A is largest");
        }else if(b>=c){
            System.out.println("B is largest");
        }else{
            System.out.println("C is largest");
        }
    }
    

   

    

 



















}   
 