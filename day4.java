import java.util.Arrays;

public class day4 {
    public static void main(String[] args){
        // rotate r=new rotate();
        // System.out.println(r.rotateString("abcde","mahi"));

    anagram a=new anagram();
    System.out.println(a.anagram1("mahima","himama"));
    
    }
}
class rotate{
    public boolean rotateString(String s,String goal){
        if(s.length()!=goal.length()){
            return false;
        }

        String doubled=s+s;
        return doubled.contains(goal);
    }
}
class anagram{
    public boolean anagram1(String a,String b){
        if(a.length()!=b.length()){
            return false;
        }
        char arr1[]=a.toCharArray();
        char arr2[]=b.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        return Arrays.equals(arr1,arr2);
        
    }
}