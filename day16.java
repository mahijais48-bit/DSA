    public class day16{
        public static void main(String[] args){
           int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
           //setZero(arr) ;
           rotateMatrix(arr) ;
             for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr.length;j++)
        System.out.println(arr[i][j]);
        }
        }

        
//rotate matrix 90 degree
        static void rotateMatrix(int arr[][]){
            int n=arr.length;
            for(int i=0;i<n-1;i++){
                for(int j=i+1;j<n;j++){
                    int temp=arr[i][j];
                    arr[i][j]=arr[j][i];
                    arr[j][i]=temp;
                }
            }
            for(int i=0;i<n;i++){
                int left=0;
                int right=n-1;
                while(left<right){
                    int temp=arr[i][left];
                    arr[i][left]=arr[i][right];
                    arr[i][right]=temp;
                    left++;
                    right--;
                }
            }
        }
//set zero matrix
        static void setZero(int [][] matrix){
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        int n = matrix.length;
        int m = matrix[0].length;
        int col0 = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    if (j != 0) {
                        matrix[0][j] = 0;
                    } else {
                        col0 = 0;
                    }
                }
            }
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (matrix[i][j] != 0) {
                    if (matrix[0][j] == 0 || matrix[i][0] == 0) {
                        matrix[i][j] = 0;
                    }
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int j = 0; j < m; j++) {
                matrix[0][j] = 0;
            }
        }

        if (col0 == 0) {
            for (int i = 0; i < n; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}