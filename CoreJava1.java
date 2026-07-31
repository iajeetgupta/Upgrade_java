public class CoreJava1 {
    // public static void main(String[] args) {
    //   //(11)Write a program for bitwise leftshift operator ? 
    //   int a = 15, b = 2,c;
    //   c=a<<b; // << this operatoe is call by biwise leftshift
    //   System.out.print("value of c = " + c);  
    // }

/* 
biwise and(&)  
bitwise or(|) 
bitwise xor(^) 
bitwise complement(~) 
bitwise left shift(<<) 
biwise right shift(>>) 
*/
    
    // public static void main(String[] args) {
    //     //(12)Write a program for bitwise complement operator ? 
    //     int a = 15,b;
    //     b = ~a; //bitwise complement(~)
    //     System.out.println("value of c = "+b);
    // }
    // public static void main(String[] args) {
    //     //(13)Write a program for bitwise and operator ? 
    //     int a=14,b=7,c;
    //     c=a&b;
    //     System.out.println("value of c = "+c);
    // }

    // public static void main(String[] args) {
    //     //(14)Write a program for increment operator ?
    //     int a=5,b,c;
    //     b=a++ + ++a;
    //     c=++a + a++;
    //     System.out.println("value of a = "+a);
    //     System.out.println("value of b = "+b);
    //     System.out.println("value of c = "+c);
    // }

    // public static void main(String[] args) {
    //     //(15)Write a program for decrement operator ? 
    //     int a = 8,b,c;
    //     b=--a;
    //     c=a--;
    //     System.out.println("value of a = " +a);
    //     System.out.println("value of b = " +b);
    //     System.out.println("value of c = "+c);
    // }

    // public static void main(String[] args) {
    //     //(16)Write a program to check whether an inputted number is even or not using simple if ? 
    //     int a = 6;
    //     if(a%2==0){
    //         System.out.println("number is even");
    //     }else{
    //         System.out.println("not even num");
    //     }
    // }

    // public static void main(String[] args) {
    //     //(17)Write a program to input two integer number and find the greater one using if else ?
    //     int a = 5, b = 7;
    //     if(a>b){
    //         System.out.println("a is greater");
    //     }else{
    //         System.out.println("b is greater");
    //     }
    // }

    // public static void main(String[] args) {
    //     //(18)Write a program to input a year and check whether it is leap year or not using nested if ?
    //     int year = 2021;
    //     // if((year % 4 == 0) || ( year % 400 == 0 && year % 100 != 0 )){ // without using nested if ------
    //     //     System.out.println("Leap Year");
    //     // }else {
    //     //     System.out.println("not Leap yaer");
    //     // }
    //     if(year% 400 ==0){ // print by using nested if ----------
    //         if(year % 100 != 0){
    //             System.out.println("Leap yera");
    //         }
    //         else{
    //             System.out.println("not leap year");
    //         }
    //     }else if(year % 4 ==0){
    //         System.out.println("leap yaer");
    //     }else{
    //         System.out.println("not leap year");
    //     }
    // }

    public static void main(String[] args) {
        //(19)Write a program to input three integer number and find the greatest one using nested if ? 
        int  a = 85, b = 125,c = 65;
        if(a>b){
            if(a>c){
                System.out.println("a is greater");
            }else {
                System.out.println("c is greater");
            }
        }else if (b>c){
            System.out.println("b is greater");
        }else {
            System.out.println(" c is greater");
        }
    }


}
