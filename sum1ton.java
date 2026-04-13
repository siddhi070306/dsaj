import java.util.Scanner;
public class sum1ton {
    public void num(int i ,int sum){
        if(i<0){
            System.out.println(sum);
            return;
        }
        num(i-1, sum+i);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        sum1ton obj=new sum1ton();
        obj.num(n,0);
    }
}
