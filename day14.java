  import java.util.Arrays;

public class day14{
    public static void main(String[] args)
    {
        int[] arr = {2,-4,-1,3,-9,7};
        
         rearrangeArray(arr);
          for(int i=0;i<arr.length;i++)
          {
              System.out.println(arr[i]);
            }
    }
     static int[] rearrangeArray(int[] nums) {
        int neg=1;
        int pos=0;
        int n=nums.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                ans[neg]=nums[i];
                neg+=2;
            }else{
                ans[pos]=nums[i];
                pos+=2;
            }
        }
        return ans;
        
    }
}
  
  
  
 