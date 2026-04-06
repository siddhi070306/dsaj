import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        System.out.println("how many line want to print star in");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        // p1(n);
        // p2(n);
        // p3(n);
        // p4(n);
        p5(n);
        p6(n);
    }

    // use seperate function and then write the code
    public static void p1(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    //output--> * * *
//              * * *
//              * * *
    public static void p2(int n){
        for(int i=1;i<n;i++){
            for (int j=1;j<i;j++){
                System.out.print(" "+j);
            }
            System.out.println();
        }
    }
    // output--->
    //          1
    //          1 2
    //          1 2 3             

    public static void p3(int n){
        for(int i=0;i<n;i++){
            for (int j=0;j<i;j++){
                System.out.print(" "+i);
            }
            System.out.println();
        }
    }
    // output--> 
    //         1
    //         2 2 
    //         3 3 3
    //         4 4 4 4
    public static void p4(int n){
        for(int i=1;i<n;i++){
            for (int j=1;j<n-i+1;j++){
                System.out.print(" "+j);
            }
            System.out.println();
        }
    }
    // output--> * * * *
    //           * * *
    //           * *
    //           *   
      public static void p5(int n){
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                 System.out.print(" ");
            }
            //star
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");                    
            }
            //space 
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
    }   
    // output-->    *  
    //             ***
    //            *****
        

}
      public static void p6(int n){
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<i;j++){
                 System.out.print(" ");
            }
            //star
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");                    
            }
            //space 
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
    }   

}
// output-->
//             *******
//              *****
//               ***
//                *

//when we combine and run p5 and p6
//     *    
//    ***
//   *****
//  *******
// *********
// *********
//  *******
//   *****
//    ***
//     *

}