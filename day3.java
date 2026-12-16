public class day3 {
    public static void main(String[] args){
        Solution s=new Solution();
        s.largestOddNumber("248954");
        System.out.println(s);
    }
}
class Solution {
    public String largestOddNumber(String s) {
        int end = -1;
        for (int i = s.length() - 1; i >= 0; i--) {
            int digit = s.charAt(i) - '0';
            if (digit % 2 != 0) {
                end = i;
                break;
            }
        }

        if (end == -1) {
            return "";
        }

        int start = 0;
        while (start < end && s.charAt(start) == '0') {
            start++;
        }

        return s.substring(start, end + 1);
    }
}