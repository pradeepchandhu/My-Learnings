package My_Learnings.Java.Bonus_1;

public class Armstrong {
    public static void check(int n){
        int original=n;
        int sum=0;
        System.out.println();
        while(n>0){
            int digit= n%10;
            sum+=digit*digit*digit;
            n=n/10;


        }
        if(sum==original){
            System.out.println("is Armstrong");
        }
        else{
            System.out.println("is not Armstrong");
        }
    }
}
