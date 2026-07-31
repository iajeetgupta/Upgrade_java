public class AlphaAdvStarPattern {

    public static void PrintStarPattern(int n){
        //using nested lopps--------
        for(int i = 1; i<=n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        PrintStarPattern(4);
        
    }
}
