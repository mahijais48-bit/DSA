import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class day17 {
    public static void main(String[] args){
    int arr[]={-1, 0, 1, 2, -1, -4};
    int n=arr.length;

        // int[][] arr = {
        //     {1, 2, 3},
        //     {4, 5, 6},
        //     {7, 8, 9}
        // };

        List<List<Integer>> result = triplet(n,arr);
        System.out.println(result);


        // List<Integer> result = spiralOrder(arr);
        // System.out.println(result); 


      
        //  List<List<Integer>> result = generate(4);
        // System.out.println(result); 

    }
    //3sum
    static List<List<Integer>>triplet(int n,int[]num){
        List<List<Integer>>ans=new ArrayList<>();
        Arrays.sort(num);
        for(int i=0;i<n;i++){
            if(i>0 && num[i]==num[i-1]){
            continue;
            }
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum=num[i]+num[j]+num[k];
                if(sum<0){
                    j++;

                }else if (sum>0){
                    k--;
                }else{
                    List<Integer>temp=new ArrayList<>();
                    temp.add(num[i]);
                    temp.add(num[j]);
                    temp.add(num[k]);
                    ans.add(temp);

                    j++;
                    k--;
                    while(j<k && num[j]==num[j-1]){
                        j++;
                    }
                    while(j<k && num[k]==num[k+1]){
                        k--;
                    }
                }
            }
        }
        return ans;
    }

    //pascal triangle

    static List<Integer> generateRow(int row){
        long ans=1;
        List<Integer>ansRow=new ArrayList<>();
        ansRow.add(1);

          for (int col = 1; col < row; col++) {
            ans = ans * (row - col);
            ans = ans / col;
            ansRow.add((int) ans);
        }

        return ansRow;
    }

    static  List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 1; i <= numRows; i++) {
            ans.add(generateRow(i));
        }
        return ans;
    }
//spiralOrder
    static List<Integer>spiralOrder(int[][] mat){
        List<Integer>ans=new ArrayList<>();
        if(mat==null||mat.length==0||mat[0].length==0){
            return ans;
        }
        int n=mat.length;
        int m=mat[0].length;
        int left=0,right=m-1;
        int top=0,bottom=n-1;

        while(left<=right && top<=bottom){
            for(int i=left;i<=right;i++){
                ans.add(mat[top][i]);
            }
            top++;

            for(int i=top;i<=bottom;i++){
                ans.add(mat[i][right]);
            }
            right--;

            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    ans.add(mat[bottom][i]);
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    ans.add(mat[i][left]);
                }
                left++;
            }
        }
        return ans;
    }
}