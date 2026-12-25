import java.util.Arrays;
import java.util.HashMap;

public class day12 {
 public static void main(String[] args){
         int arr1[]={1,2,4,2,0,9};
         int target=11;
         int[] ans = twoSum(arr1, target);
        System.out.println(Arrays.toString(ans));
            int n=arr1.length;
    //System.out.println(maxSubarray(arr1));
    }

//two sum
static int[] twoSum(int[] nums,int target){
int n=nums.length;
HashMap<Integer,Integer> map=new HashMap<>();
for(int i=0;i<n;i++){
    int move =target-nums[i];
    if(map.containsKey(move)){
        return new int[]{map.get(move),i};
    }else{
        map.put(nums[i],i);
    }
}
return new int []{-1,-1};

}


//maxSubarray
    static int maxSubarray(int[] nums){
        int currentsum=nums[0];
        int maxsum=nums[0];
        for(int i=1;i<nums.length;i++){
            currentsum=Math.max(nums[i],currentsum+nums[i]);
            maxsum=Math.max(maxsum,currentsum);
        }
        return maxsum;
    }
   
}
