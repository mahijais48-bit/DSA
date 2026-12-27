import java.util.Arrays;

public class day13 {
    public static void main(String[] args)
    {
        int[] arr = {2,4,3,4,3,3,3,3,};
        // sortZeroOneTwo(arr);
        // for(int i=0;i<arr.length;i++)
        //     {
        //         System.out.println(arr[i]);
        //     }
         System.out.println(subarray(arr));
            //System.out.println(majorityElement(arr));
        
    }
    //subarray by kadanes

    static int subarray(int arr[]){
        int n=arr.length;
        long maxi=Integer.MIN_VALUE;
        int sum=0;

        long start=-1;
        long startans=-1;
        long endans=-1;

        for(int i=0;i<n;i++){
            if(sum==0){
                start=i;

            }
            sum+=arr[i];
            if(sum>maxi){
                maxi=sum;
                startans=start;
                endans=i;
            }
            if(sum<0){
                sum=0;
            }
           
        }
         System.out.println(startans+" ,"+endans);
        
        return (int)maxi;
    }

    //majority element
    static  int majorityElement(int[] nums) {
        int el=0,count=0;
        for(int i=0; i<nums.length;i++){
            if(count==0){
                count=1;
                el=nums[i];
                
            }else if(nums[i]==el){
                count++;
            }else{
                count--;
            }

        }
        int  count1=0;
        for(int i=0;i<nums.length;i++){
            if(el==nums[i]){
                count++;
            }
        }
        if(count>nums.length/2){
            return el;
        }
        return -1;
    }

    //optimal if sortZeroOneTwo
    static void swap(int a[],int i,int j)
    {
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;

    }
    static void sortZeroOneTwo(int a[]){
        int high=a.length-1,mid=0,low=0;
        while(mid<=high){
            if(a[mid]==0){
                swap(a,low,mid);
                mid++;
                low++;
            }else if(a[mid]==1){
                mid++;
            }else{
                swap(a,mid,high);
                high--;
            }
        }
    }

}

