import java.util.Scanner;

public class PraticesQun2 {
    public static void main(String[] args) {
        // Largest(4, 2, 8);
        // EvenOdd(3);
        // CheckLeapYaer(2014);
        // CalculateStudentGrade(46);
        // CheckVowel('e');
        // CheckUpperOrLower('1');
        // checkVoteforEligible(15);
        // divisibleByBothNum(55);
        // simpleCalculator(5, 5);
        // checkTriangleOrnot(50, 70, 70);    
        // System.out.println("This is angle : " + checkTriangleOrNot2(60, 60, 70));
        // sumOfTwoNum(15, 2);
        // System.out.println("sum is : " + sumOfTwoNum2(5, 4));
        // System.out.println((checkEven(46)));
        // System.out.println(checkEvenOrOdd(21));
        //Reverse a number
   
       System.out.print(countDigits(10));

    }
    //Find the largest among three numbers.
    public static void Largest(int a, int b, int c){
        if(a>b && a>c){
            System.out.println("A is the largest");
        }else if(b>a && b>c){
            System.out.println("B is the largest");
        }else{
            System.out.println("C is the largest");
        }

    }
    // Check whether a number is even or odd.
   public static void EvenOdd(int a){
    if(a%2==0){
        System.out.println("Even num");
    }else{
        System.out.println("Odd");
    }
   }

    //Check whether a year is a leap year.
    public static void CheckLeapYaer(int Year){
        if(Year%4==0){
            System.out.println("Leap Year");
        }else{
            System.out.println("not leap year");
        }  
    }

    // Calculate a student's grade based on marks.
    public static void CalculateStudentGrade(int marks){
        if(marks<=33){
            System.out.println("Fail");
        }else if(marks>=34 && marks <=42){
            System.out.println("D Grade");
        }else if(marks>=43 && marks <=51){
            System.out.println("C Grade");
        }else if(marks>=52 && marks<=61){
            System.out.println("B Grade");
        } else if(marks>=62 && marks<=71){
            System.out.println("A grade");
        }else if(marks>=72 && marks<=81){
            System.err.println("E Grade");
        }else if(marks>=82 && marks<=100){
            System.out.println("O Grade");
        }
        
    }

    //Check whether a character is a vowel or consonant.
    public static void CheckVowel(char ch){
        if((ch=='a')||(ch=='e')||(ch=='i')||(ch=='o')||(ch=='u')){
            System.out.println("Vowel");
        }else{
            System.out.println("Consonant");
        }

    }
    // Check whether a character is uppercase or lowercase.
   
    public static void CheckUpperOrLower(int ch){
        if(ch>='A'&& ch<='Z'){
            System.out.println("This is Uppercase");
        }else if(ch>='a'&& ch<='z'){
            System.out.println("This is lowercase");
        }else{
            System.out.println("not alphabets ");
        }
    }
    //Check whether a person is eligible to vote.
    public static void checkVoteforEligible(int age){
        if(age>=18){
            System.out.println("This Perosn is eligible for vote");
        }else{
            System.out.println("This person is not eligible for vote due to less then 18 year");
        }
    }

    //Check whether a number is divisible by both 5 and 11.

    public static void divisibleByBothNum(int num){
        if(num % 5 == 0 && num % 11 ==0){
            System.out.println("This number is divisible by both 5 and 11");

        }else{
            System.out.println("This number is not divisible by both number");
        }
    }

    // Create a simple calculator using switch.
    public static void simpleCalculator(int a, int b){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter operator (+,-,*,/,%) : ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+': System.out.println("sum : " +(a+b));
                break;
            case '-': System.out.println("Sub : "+(a-b));
                break;
            case '*': System.out.println("multi : "+(a*b));
                break;
            case '/': System.out.println("divi : "+(a/b));
                break;
            case '%': System.out.println("mod : "+(a%b));
                break;
        
            default: System.out.println("Invalid credaitions");
                break;
        }
    }

    // Check whether a triangle is valid based on its angles.
    public static void checkTriangleOrnot(int a , int b, int c){
        if(a+b+c==180 && a>0 && b>0 && c>0){
            System.out.println("This is a valid triangle");
        }else{
            System.out.println("its not valid triangle");
        }
    }  
    
      public static boolean checkTriangleOrNot2(int a , int b, int c){
        if(a+b+c==180 && a>0 && b>0 && c>0){
            return true;
        }
        return false;
    }

    public static void sumOfTwoNum(int a, int b){
        System.out.println("Sum is : "+(a+b));
    }

    public static int sumOfTwoNum2(int a, int b){
        return a+b;
    }

    public static boolean checkEven(int num){
        if(num%2==0){
            return true;
        }
        return false;
    }

    public static String checkEvenOrOdd(int num){
        if(num%2==0){
            return "Even number";
        }
        return "Odd number";
    }

    //Count the digits
    public static int countDigits(int num){
        int numberofunit=0;
        while(num>0){
            num=num/10;
            numberofunit++;
        }
        return numberofunit;
        
    }







}



    
    




   








