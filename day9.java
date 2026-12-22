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

//second largest
     static int secondLargestElement(int[] nums) {
        if (nums == null || nums.length < 2) {
            return -1;
        }

        long largest = Long.MIN_VALUE;
        long slargest = Long.MIN_VALUE;

        for (int num : nums) {
            if (num > largest) {
                slargest = largest;
                largest = num;
            } else if (num > slargest && num < largest) {
                slargest = num;
            }
        }

        if(slargest==Long.MIN_VALUE){
            return -1;
        }else{
            return (int)slargest;
        }
    }
    //dublicate remove

    static int dublicate(int arr[],int n){
        int i=0;
        for(int j=1;j<n ;j++){
            if(arr[j]!=arr[i]){
                arr[i+1]=arr[j];
                i++;
            }
        }

        return (i+1);
    }

//rotate a array
static int[] rotate(int arr[],int n){
    int temp=arr[0];
    for(int i=1;i<n;i++){
        arr[i-1]=arr[i];

    }
    arr[n-1]=temp;
    return arr;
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




    static void reverse(int arr[],int start,int last){
        while(start<last){
            int temp=arr[start];
            arr[start]=arr[last];
            arr[last]=temp;
            start++;
            last--;
        }
    }
    static void rotateArraybyk(int arr[],int k){
        int n=arr.length;
        k=k%n;
        if(k==0){
            return;
        }
        if(arr==null||arr.length<=1){
            return;
        }
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
    }
public static void main(String[] args){
    int arr[]={1,2,3,4,5,6};
    int n=arr.length;
    int k=34;
     //System.out.println(secondLargestElement(arr));
    
    //   System.out.println(rotate(arr,n));
   rotateArraybyk(arr,k);
     for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
    //  System.out.println(largestArr(arr));
    //System.out.println(issort(arr,n));
  
    // System.out.println(dublicate(arr,n));
}


    
}

