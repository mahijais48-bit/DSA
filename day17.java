import java.util.ArrayList;
import java.util.List;

public class day17 {
    public static void main(String[] args){
    
        // int[][] arr = {
        //     {1, 2, 3},
        //     {4, 5, 6},
        //     {7, 8, 9}
        // };

        // List<Integer> result = spiralOrder(arr);
        // System.out.println(result); 
        generate(4);
         List<List<Integer>> result = generate(4);
        System.out.println(result); 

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