import java.util.Scanner;

public class Function {
    public static int add(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no. 1");
        int a =in.nextInt();
        System.out.println("Enter no. 2");
        int b =in.nextInt();
        return a+b;
    }
        public static int sub(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no. 1");
        int a =in.nextInt();
        System.out.println("Enter no. 2");
        int b =in.nextInt();
        return a-b;
        }
        public static int multi(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no. 1");
        int a =in.nextInt();
        System.out.println("Enter no. 2");
        int b =in.nextInt();
        return a*b;
        }
    
    public static void main(String[] args) {
        System.out.println(add());
        System.out.println(sub());
        System.out.println(multi());
    }
    
}
