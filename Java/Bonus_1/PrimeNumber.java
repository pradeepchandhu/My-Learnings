package My_Learnings.Java.Bonus_1;

public class PrimeNumber {
    public static void check(int n){
        if(n<2){
            System.out.println("Not a prime");
        }
        double k=Math.sqrt(n);
        boolean isPrime=true;
        for(int i=2;i<k;i++){
            if(n%i==0){
                isPrime=false;
                break;
            }
        }
        if(isPrime){
            System.out.println(n+"is Prime");
        }
        else{
            System.out.println(n+"is Not prime");
        }
    }
}
