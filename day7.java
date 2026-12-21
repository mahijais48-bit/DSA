public class day7 {
    //selection
    static int[] selection(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        for(int i=0;i<n;i++){
             System.out.println(arr[i]);
        }
        return arr;

    }


    //bubble sort

    static int[] bubblesort(int arr[]){
        int n=arr.length;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int i=0;i<n;i++){
             System.out.println(arr[i]);
        }
        return arr;
    }
//insertion
    static int[] insertionsort(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
            
        }
            for(int i=0;i<n;i++){
             System.out.println(arr[i]);
        }
        return arr;
        
    }
    public static void main(String[] args){
        int arr[]={34,45,23,11,9};
        insertionsort(arr);
       // selection(arr);
        //bubblesort(arr);      
    }
    
}
