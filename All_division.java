import java.util.Scanner;

public class All_division {
     public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int n=in.nextInt();
        for(int i=1;i<=Math.sqrt(n);i++){
             if(n%i==0){
                System.out.print(" "+i);
                if((n/i)!=i){
                   System.out.print(" "+n/i);
                   System.out.print(" "+n/i);
                }
             }
        }
    }
}
