import java.util.Scanner;

public class PassFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
         System.out.print("Enter the marks: ");
        int marks =sc.nextInt();
    
     
        if (marks>=90 && marks<=100){
            System.out.println("O Grade");
            
        }

        if(marks>=80 && marks<=89){
            System.out.println("E Grade");
        }
        if(marks>=70 && marks<=79){
            System.out.println("A Grade");
        }
        if(marks>=60 && marks<=69){
            System.out.println("B Grade");
        
        }
        if (marks>=50 && marks<=59) {
            System.out.println("C Grade"); 
        }
        if(marks>=40 && marks<=49){
            System.out.println("D Grade");
        }
        if(marks>=0 && marks<=39){
            System.out.println("Fail");

        }if(marks<0 || marks >100){
            System.out.println("Invalid Num");
        }
      
    }
}
