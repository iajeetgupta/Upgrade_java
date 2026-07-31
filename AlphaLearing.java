public class AlphaLearing {
     public static void main(String[] args) {
        // SumOfTwoNum(4, 6);
        // simpleOFintrest(2500, 5, 12);
        // FindMaxOfThreeNum(45, 8, 39);
        // FindIfNumIsPrime(7);//////
        // SumofFirstNaturalNumber(4);
     }

    public static void SumOfTwoNum(int a, int b){
        int z = a+b;
        System.out.println("Sum of two num : " + z);
    }

    public static void simpleOFintrest(int p, int q,int r){
        int SI = (p*q*r)/100;
        System.out.println("SimpleIntrest : " + SI);
    }

    public static void FindMaxOfThreeNum(int a, int b, int c ){
        if(a>b){
            if(a>c){
                System.out.println("A is greater : " + a);
            }else{
                System.out.println("C is greater : " + c);
            }
        }else if(b>c){
            System.out.println("B is greater : " + b);
        }else{
            System.out.println("C is greater : " + c);
        }
    }

    public static void FindIfNumIsPrime(int n){
        int num =2;
        while (num<0) {
            if(n%num==0){
                System.out.println("Not Prime");
            }
            else{
                num=num+1;
                System.out.println("IS Prime");
            }
            System.out.println(); 
        }
    }

    public static void SumofFirstNaturalNumber(int n){
        int num=1;
        int sum =0;
        while (num<=n) {
            sum=sum+num;
            num=num+1;
            System.out.println(sum);
        }
        System.out.println();
    }



 
 
    
}
