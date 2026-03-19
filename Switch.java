import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        System.out.println("enter fruits names mango,apple,grapes");
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch (fruit) {
            case "mango":
                System.out.println("King of fruits");
                break;
            case "apple":
                System.out.println("Red sweet fruit");
                break;
            case "grapes":
                System.out.println("summer fruit");
                break;
                default:{
                    System.out.print("enter correct spelling");
                }
        }
    }
}
