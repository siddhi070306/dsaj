import java.util.Arrays;
import java.util.Scanner;

public class Array{
    public static void main(String[] args) {
        // int[] arr={1,2,3,4,5};
        //or way to write
        Scanner in =new Scanner(System.in);
        int[] arr=new int[5]; 
        for(int i=0;i<arr.length;i++){
            arr[i]=in.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
}