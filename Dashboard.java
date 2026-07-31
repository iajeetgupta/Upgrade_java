import java.util.Scanner;

class Dashboard {
    public static void main(String[] args) {
        
        // dashboard("Madhav", "Admin","Madhav","12345");
        // dashboard("Debendra", "Tutor","Debendra","12345");
        // dashboard("Ajeet", "Student","AjAjeet","12345");
        // dashboard("Rahul", "Student","AjAjeet","12345");
        // PrintAllEven(50);
        // PrintAllOdd(50);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the starting num : ");
        int a = sc.nextInt();
        System.out.print("Enter the ending num : ");
        int b = sc.nextInt();
        PrintTheGivenRange(a, b);
       
    }
    
    public static void dashboard(String name, String role, String userName, String password){
        
        if( userName.equals("Madhav") && password.equals("12345") && role.equals("Admin")){
            System.out.println("Welcome to Admin panel "+name);
        }
        else if(userName.equals("Debendra") && password.equals("12345") && role.equals("Tutor")){
            System.out.println("Welcome to Tutor panel "+name);
        }
        
        else if(userName.equals("AjAjeet") && password.equals("12345") &&role.equals("Student")){
            System.out.println("Welcome to Student Panel "+name);
        }
        
        else{
            System.out.println("Invalid credentials!");
        }    
        
    }
//print evens num of given in range 
    public static void PrintAllEven(int n){
        System.out.print("All Even numbers btw the given range : ");
        for(int i =1; i<=n; i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }
    }
    // print odd number of given in range
    public static void PrintAllOdd(int n){
        System.out.print("All odd number are there in range : ");
        for(int i=1;i<=n; i++){
            if(i%2!=0){
                System.out.print(i+" ");
            }
        }
    }

    //
    public static void PrintTheGivenRange(int a, int b){
       for(int i=a;i<=b; i++){
        if(i%2==0){
            System.out.println(i);
        }
       }

    }


}



// Create a functions to print all even numbers up to a given input range.