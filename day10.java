import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

public class day10 {
        public static void main(String[] args){
    int arr[]={7,8,9,10};
    int arr1[]={1,2,3,4,9};
    int n=arr.length;
        unionOptimal(arr,arr1);
        //optimalMoveZeros(arr,n);
        // moveZeros(arr,n);

     for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
}
//optimal solution of union




    static int[] unionOptimal(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int i = 0, j = 0;

        ArrayList<Integer> unionList = new ArrayList<>();

        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) {
                addIfNotDuplicate(unionList, arr1[i]);
                i++;
            } else {
                addIfNotDuplicate(unionList, arr2[j]);
                j++;
            }
        }

        while (i < n) {
            addIfNotDuplicate(unionList, arr1[i]);
            i++;
        }

        while (j < m) {
            addIfNotDuplicate(unionList, arr2[j]);
            j++;
        }

        int[] result = new int[unionList.size()];
        for (int k = 0; k < unionList.size(); k++) {
            result[k] = unionList.get(k);
        }
        return result;
    }

    private static void addIfNotDuplicate(ArrayList<Integer> list, int val) {
        if (list.isEmpty() || list.get(list.size() - 1) != val) {
            list.add(val);
        }
    }












//move zeros
    static void moveZeros(int arr[],int n){
        ArrayList<Integer>temp=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                temp.add(arr[i]);
            }
        }
        for(int i=0;i<temp.size();i++){
            arr[i]=temp.get(i);

        }
        for(int i=temp.size();i<n;i++){
            arr[i]=0;
        }
    }
 HashSet<Integer> st=new HashSet<>();
    //optimal approach of moveZeros
    static void swap(int arr[],int s,int l){
       
            int temp=arr[s];
            arr[s]=arr[l];
            arr[l]=temp;
    }
    static int[]  optimalMoveZeros(int arr[],int n)
    {
        if(arr==null||n<=1){
            return arr;
        }
        int j=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
            j=i;
            break;
            }
        }
        if (j == -1) {
        return arr; 
    }
        for(int i=j+1;i<n;i++){
            if(arr[i]!=0){
                swap(arr,i,j);
                j++;
            }
            
        }
        return arr;
        
    }




    //union of two sorted array

    static int [] union1(int arr[],int arr1[]){
        TreeSet<Integer>st=new TreeSet<>();
        for(int i=0;i<arr.length;i++){
            st.add(arr[i]);
        }
        for(int i=0;i<arr1.length;i++){
            st.add(arr1[i]);
        }
        int temp[]=new int[st.size()];
        int idx=0;
        for(int x:st){
            temp[idx]=x;
            idx++;
        }
        return temp;
    

    }


}
