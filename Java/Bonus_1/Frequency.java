package My_Learnings.Java.Bonus_1;

public class Frequency {
    public static void ofChars(String s){
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int c=0;
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                    c++;
                }
            }
            System.out.println("frequency of "+ch+" is "+c);
        }
    }
}
