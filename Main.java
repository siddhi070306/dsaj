import java.util.Scanner;

class Main {
    public static void main(String[] args) {
   System.out.println("Temp conversion");
   System.out.println("Enter temp in celcius");
   Scanner sc =new Scanner(System.in);
   float cel = sc.nextInt();
   float far = (9/5)*cel +32;
   System.out.println(far +" farh");
    }
  }
