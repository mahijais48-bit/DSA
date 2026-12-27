import java.util.Arrays;

public class day13 {
    public static void main(String[] args)
    {
        int[] arr = {0, 1, 2, 0, 1, 2, 1, 2, 0, 0, 0, 1};
        sortZeroOneTwo(arr);
        for(int i=0;i<arr.length;i++)
            {
                System.out.println(arr[i]);
            }
        
    }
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

