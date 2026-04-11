import java.util.Scanner;
public class Num1toN {
    public void num(int i,int n){
        if(i>n){
            return;
        }
        num(i+1,n);
        System.out.println(i);

        //num(i+1,n)
        //print   ................this gives rev order from N to 1 

        //print
        //num(i+1,n) ..................this give proper of from 1 to N
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        Num1toN obj=new Num1toN();        
        obj.num(1,n);
    }

    
}
