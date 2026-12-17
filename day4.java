import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class day4 {
    public static void main(String[] args){
        // rotate r=new rotate();
        // System.out.println(r.rotateString("abcde","mahi"));

        SortCharactersbyFrequency s=new SortCharactersbyFrequency();
       System.out.println( s.checker("mahimaa"));


    // anagram a=new anagram();
    // System.out.println(a.anagram1("mahima","himama"));
    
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

class SortCharactersbyFrequency{
    public List<Character> checker(String s){

       
        HashMap<Character,Integer>map=new HashMap<>();
       for(int i=0;i<s.length();i++){
           char ch=s.charAt(i);
          map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        List<Character>ans=new ArrayList<>();
        for(int freq=s.length()-1;freq>0;freq--){
            for(char ch='a';ch<='z';ch++){
                if(map.getOrDefault(ch,0)==freq)
                    {
                        ans.add(ch);
                    }
            }
        }

        return ans;


    }
}
