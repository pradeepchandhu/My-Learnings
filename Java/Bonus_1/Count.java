package My_Learnings.Java.Bonus_1;

public class Count {
    public static void vowels(String s) {
        System.out.println();
        String sl= s.toLowerCase();
        int c=0;
        for(int i=0;i<sl.length();i++){
            if(sl.charAt(i)=='a' ||sl.charAt(i)=='e'||sl.charAt(i)=='i'||sl.charAt(i)=='o'||sl.charAt(i)=='u'){
                c++;
            }   
        }
        System.out.println(c);
    }
}
