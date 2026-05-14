import java.util.Scanner;

public class codeforces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int sum = 0, max = -68;
            for (int i = 0; i < 7; i++) {
                int x = sc.nextInt();
                sum += x;
                if (x > max) max = x;
            }
            System.out.println(2 * max - sum);
        }
        sc.close();
    }
}
