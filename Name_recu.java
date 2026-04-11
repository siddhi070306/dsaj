import java.util.Scanner;

public class Name_recu {

    public void name(int count, int n) {
        if (count > n) {   // Base case: stop when count exceeds n
            return;
        }
        System.out.println("sid");  // Print the name
        name(count + 1, n);         // Recursive call with count+1
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Name_recu obj = new Name_recu();
        obj.name(1, n);   // Start counting from 1
    }
}