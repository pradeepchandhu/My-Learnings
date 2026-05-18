package My_Learnings.Java.Bonus_1;

public class Fibonacci {
    public static void print(int n){
        int a=0,b=1;
        int i=0;
        while(i<n){
            System.out.print(a+" ");

            int next=a+b;
            i++;
            a=b;
            b=next;
        }
        
    }
}
