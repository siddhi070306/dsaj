public class Recursion {
    int ctr=0;
    public void fun(){
        if(ctr==3)
            return;
        System.out.println(ctr);
        ctr++;
        fun();
    }
    public static void main(String[] args) {
        Recursion obj = new Recursion();
        obj.fun();
        //fun () is not static is liye object initialize karke func() call karna pada
    }
}
