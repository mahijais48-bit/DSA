public class day15 {
    public static void main(String[] args){
    int arr[]={7,8,9,10};
    int arr1[]={1,2,3};
    int n=arr1.length;
      permutation(arr1);
     for(int i=0;i<arr1.length;i++){
        System.out.println(arr1[i]);
    }

     }
     static void swap(int arr[],int start,int last){
        int temp=arr[start];
        arr[start]=arr[last];
        arr[last]=temp;

     }
     static void rev(int arr[],int start,int last){
        while(start<last){
            swap(arr,start,last);
            start++;
            last--;
        }
     }
     static void permutation(int arr[]){
        int idx=-1;
        int n=arr.length;
        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                idx=i;
                break;
            }
        }
        if(idx==-1){
            rev(arr,0,n-1);
            return;
        }
        for(int i=n-1;i>idx;i--){
            if(arr[i]>arr[idx]){
                swap(arr,i,idx);
                break;
            }
        }
        rev(arr,idx+1,n-1);

     }
}
