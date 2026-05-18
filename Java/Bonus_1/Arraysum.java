package My_Learnings.Java.Bonus_1;

public class Arraysum {
    public static void sum(int[] arr){
        int a=0;
        for(int i=0;i<arr.length;i++){
            a+=arr[i];
        }
        System.out.println(a);
    }
}
