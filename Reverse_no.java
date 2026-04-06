public class Reverse_no {
    public static void main(String[] args) {
        
        int num=45767;
        int ans=0;
        
        while(num>0){
            int rem=num%10;
            num/=10;
            ans=ans*10+rem;
          
             }
             System.out.println(ans);
             System.out.println(ans);
            }
}
