import java.util.Scanner;
public class Nto1 {
    public void num(int i, int n){
        if(i<1){
            return;
        }
        System.out.println(i);
        num(i-1, n);

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        Nto1 obj=new Nto1();
        obj.num(n, n);
    }
}
