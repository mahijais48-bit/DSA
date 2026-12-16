import java.lang.reflect.Array;
import java.util.Arrays;

public class day1{
    public static void main(String[] args){
        int arr[]={2,5,4,2,1,1,3};
        freq f1=new freq();
       System.out.println( f1.highest(arr));
    }

}




class freq{
    int highest(int arr[]){
        if(arr.length==0){
            return -1;
        }
        Arrays.sort(arr);

        int answer=arr[0];
        int start=0;
        int maxfreq=0;
        while(start<arr.length){
            int end=start;
            while(end<arr.length && arr[end]==arr[start]){
                end++;
                
            }
             int currentfreq=end-start;
             int currentvalue=arr[start];


        if(currentfreq>maxfreq || currentfreq==maxfreq && currentvalue < answer){
            maxfreq=currentfreq;
            answer=currentvalue;
            
        }
        start=end;
        }
        return answer;
       
    }
}






