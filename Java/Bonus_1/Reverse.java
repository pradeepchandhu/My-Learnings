package My_Learnings.Java.Bonus_1;

public class Reverse {
    public static void revstring(String s){
        for(int i=0;i<s.length();i++){
            System.out.print(s.charAt(s.length()-i-1));
        }
    }
}
