package My_Learnings.Java.Bonus_1;

public class Max_in_array {
    public static void number(int[] arr){
        int a=arr[0];
        for(int i=1;i<arr.length;i++){
            if(a>arr[i]){
                a=arr[i];
            }
        }
        System.out.println(a);
    }
}
