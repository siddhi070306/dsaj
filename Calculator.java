import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        while(true){
        System.out.println("Welcome to calculator");
        System.out.println("Enter the operation want to perform!!");
        System.out.println("+ for add");
        System.out.println("- for sub");
        System.out.println("* for multi");
        System.out.println("/ for divide");
        Scanner in=new Scanner(System.in);
        char op=in.next().charAt(0);
        System.out.println("enter no. a,b");
        int a=in.nextInt();
        int b=in.nextInt();
        if(op=='+'){
            System.out.println(a+b);
        }
        else if (op=='-'){
            System.out.println(a-b);
        }
        else if (op=='*'){
            System.out.println(a*b);
        }
        else if (op=='/'){
            if(b==0){
                System.out.println("division is not possible");
            }
            System.out.println(a/b);
        }
        if (op=='x' || op=='X') {
        break;
    }
}

    }
}
