public class day9 {
    static int largestArr(int arr[]){
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];

            }
        }
        return largest;
    }


    //is array is sort or not
    static boolean issort(int arr[],int n){
      

        for(int i=1;i<n;i++){
            if(arr[i]<=arr[i-1])
            {  

            }else{
                return false;
            }
        }
        return true;
        
    }
public static void main(String[] args){
    int arr[]={4,3,9,1,3};
    int n=arr.length;
    // for(int i=0;i<arr.length;i++){
    //     System.out.println(arr[i]);
    // }
    //  System.out.println(largestArr(arr));
    System.out.println(issort(arr,n));
}


    
}

