public class AlphaStarPattern {
    public static void main(String[] args) {

    //    //Print STAR Pattern ------
    //     for(int line = 1; line<=4; line++){ //Outer lopp
    //         //one line
    //         for(int stat=1; stat<=line; stat++){ //Inner lopp
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }

    //Print INVERTED-STAR Pattern---
    //   int n = 4;
    //     for(int i =1; i<=n; i++){
    //         for(int star =1; star<=n-i+1; star++){

    //             System.out.print("*");
    //         }

    //         System.out.println();
    //    }

    //Print HALF_PYRAMID Pattern -------
    // int n = 4;
    // for(int line =1; line<=4; line++){
    //     for(int number =1; number<=line; number++){
    //         System.out.print(number);
    //     }
    //     System.out.println();
    // }

    //Print CHARACTER  Pattern -----
    int n =4;
    char ch='A';
    for(int line =1; line<=n; line++){
        for(int chars=1; chars<=line; chars++){
            System.out.print(ch);
            ch++;
        }
        System.out.println();
    }











    }


    
}
