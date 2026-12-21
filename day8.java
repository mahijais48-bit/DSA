import java.util.ArrayList;
public class day8{







   public static void main(String[] args){
    int arr[]={34,67,11,1,45,90};
    // problem p=new problem();
    // p.mergesort(arr);
    // solution s=new solution();
    // s.quickSort(arr);
    // bubble b=new bubble();
    // b.bubblesort(arr);

    insertion ii=new insertion();
    ii.insertsort(arr);
    for(int i=0;i<arr.length;i++)
    {
        System.out.println(arr[i]);
     }
   } 
}

//insertion by recussion
class insertion{
void is(int arr[],int n){
    if(n>=arr.length){
        return;
    }
    int j=n;
    while(j>0 && arr[j-1]>arr[j]){
        int temp=arr[j-1];
        arr[j-1]=arr[j];
        arr[j]=temp;
        j--;
    }
    is(arr,n+1);
}

int[] insertsort(int arr[]){
    if(arr ==null && arr.length<=1){
        return arr;

    }
    is(arr,1);
    return arr;
}

}


//bubble sort by recurssion

class bubble{
    void bs(int arr[],int n){
        if(n<1){
            return;
        } 
        boolean swapped=false;
        for(int j=0;j<n-1;j++){
            if(arr[j+1]<arr[j]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                swapped=true;
            }
           

        }
         if(!swapped){
                return;
            }

            bs(arr,n-1);

       }

    int [] bubblesort(int arr[]){
        bs(arr,arr.length);

        return arr;
    }
}




//quick sort
class solution{
    void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    int partition (int arr[],int low,int high){
        int pivot=arr[low];
        int i=low;
        int j=high;
        while(i<j){
            while (arr[i]<=pivot && i<high){
                i++;
            }while(arr[j]>pivot && j>low){
                j--;
            }
            if(i<j){
                swap(arr,i,j);
            }
        }
        swap(arr,low,j);
        return j;
    }

    void qs(int arr[] ,int low,int high){
        if(low<high){
            int pIndex=partition(arr,low,high);
            qs(arr,low,pIndex-1);
            qs(arr,pIndex+1,high);
        }
    }

    public int[] quickSort(int[] nums){
        if(nums==null || nums.length<=1){
        return nums;
        }

        qs(nums,0,nums.length-1);
        return nums;
    }
}




//merge sort
class problem{
    void merge(int arr[],int low ,int mid,int high){
       ArrayList<Integer> temp=new ArrayList<>();
        
       int left=low;
        int right=mid+1;
        while(left<=mid && right<=high){
            if(arr[left]<arr[right]){
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }
        while(left<=mid){
            temp.add(arr[left]);
            left++;
        }
        while(right<=high){
            temp.add(arr[right]);
            right++;
        }
            for(int i=low;i<=high;i++){
                arr[i]=temp.get(i-low);
            }
    }
    void  ms(int arr[],int low,int high){
        if(low==high) return;
        int mid=(low+high)/2;
        ms(arr,low,mid);
        ms(arr,mid+1,high);
        merge(arr,low,mid,high);
    }


    int [] mergesort(int []arr){
        int n=arr.length;
        ms(arr,0,n-1);
        return arr;
    }
}

