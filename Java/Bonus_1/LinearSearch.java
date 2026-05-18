package My_Learnings.Java.Bonus_1;

public class LinearSearch {
    public static void search(int[] arr,int target){
        System.out.println();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("found the target at "+i);
            }
        }

    }
}
