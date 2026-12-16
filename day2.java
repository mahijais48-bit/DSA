import java.util.ArrayList;
import java.util.List;

public class day2 {
        public static void main(String[] args){
// palindrome c=new palindrome();
// String s="hsdsfdfh";
// boolean result = c.checker(s);
//         System.out.println(result);






//     List<Character> s=new ArrayList<>(List.of('a','b','c'));
//     reverse r=new reverse();
//     r.rev(s);
//    System.out.println( s); 
}}




// class palindrome{
//     public boolean checker(String s){
//         int left=0;
//         int right=s.length()-1;
//         while(left<right){
//             if(s.charAt(left)!=s.charAt(right)){
//                 return false;
//             }
//             right--;
//             left++;
//         }
//         return true;
//     }
// }














// class Solution {
//     public int sumHighestAndLowestFrequency(int[] nums) {
//       if(nums==null || nums.length==0 ){
//         return -1;
//       }
//       HashMap<Integer,Integer>map=new HashMap<>();
//       for(int x:nums){
//         map.put(x,map.getOrDefault(x,0)+1);
//       }
//       int maxfreq=0;
//       int minfreq=Integer.MAX_VALUE;
//       for(int freq:map.values()){
//         maxfreq=Math.max(maxfreq,freq);
//         minfreq=Math.min(minfreq,freq);
//       }
//     return maxfreq+minfreq;
//     }
// }



















// class reverse{
//      void rev(List<Character>s){
//         if(s==null||s.size()<=1){
//             return;
//         }

//         int left=0;
//         int right=s.size()-1;
//         while(left<right){
//             char temp=s.get(left);
//             s.set(left,s.get(right));
//             s.set(right,temp);
//             right--;
//             left++;
//         }
//     }

// }


