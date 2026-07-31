public class Demopratices { 

    public static void PrintAllOddNum(int num){
        System.out.println("This is all odd number between given range : ");
        for(int i = 1; i <= num; i++){
            if(i%2!=0){
                System.out.print(" " +i);
            }
        }
    }
    public static int PrintSumOfNum(int num){
        int sum = 0;
        while(num>0){
            int unitDigit = num % 10;
            sum = sum + unitDigit;
            num = num/10;
        }
        return sum;
    }


    
    public static void main(String[] args) {
        //write a java program to print all odd number from 1 to N
        // PrintAllOddNum(100);
        //write a java program to print sum of number 
        System.out.println("sum of given number : " + PrintSumOfNum(56));

    }
    
}
