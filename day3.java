public class day3 {
    public static void main(String[] args){
        // Solution s=new Solution();
        // s.largestOddNumber("0214638");
        // System.out.println( s.largestOddNumber("248954"));
        
        Prefix p=new Prefix();
        String str[]={ "flowers", "flow", "fly", "flight" };
    System.out.println(p.longestCommonPrefix(str));
    }
}

class Prefix {
    public String longestCommonPrefix(String[] str) {
        if (str == null || str.length == 0) {
            return "";
        }

        String first = str[0];
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            for (int j = 1; j < str.length; j++) { // '<' kiya ('<=' nahi)
                if (i >= str[j].length() || str[j].charAt(i) != ch) { // '>=' kiya
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }
}











// class Solution {
//    public String largestOddNumber(String s){
//     int end=-1;
//     for(int i=s.length()-1;i>0;i--){
//         int digit=s.charAt(i)-'0';
//         if(digit%2!=0){
//             end=i;
//             break;
//         }
        
//     }if(end==-1){
//         return "";
//     }
//     int start=0;
//     while(start<end && s.charAt(start)=='0'){
//         start++;
//     }
//     return s.substring(start,end+1);
//    }
// }