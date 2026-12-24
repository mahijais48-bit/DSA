public class day11 {
    public static void main(String[] args){
    int arr[]={7,8,9,10};
    int arr1[]={1,1,0,0,1,1,9};
    int n=arr1.length;
    // System.out.println(maxcon(arr1,n));
    //System.out.println(once(arr1,n));
       System.out.println(oncebrute(arr1,n));
   //   System.out.println(missing(arr1,n));
    //  for(int i=0;i<arr1.length;i++){
    //     System.out.println(arr1[i]);
    // }
}

//return number that appear once and the other twice
//brute force approach
static int oncebrute(int arr[],int n){
    for(int i=0;i<n;i++){
    int num=arr[i];
    int count=0;
        for(int j=0;j<n;j++){
            if(arr[j]==num){
                count++;
            }
            }
            if(count==1){
                return num;
            }
        }
    return -1;
    }

//optimal approach
static int once(int arr[], int n){
    int xor=0;
    for(int i=0;i<n;i++){
        xor=xor^arr[i];
    }
    return xor;
}


//maximum consecutive number
static int maxcon(int arr[],int n){
    int maxi=0;
    int count=0;
    for(int i=0;i<n;i++){
        if(arr[i]==1){
        count++;
        maxi=Math.max(maxi,count);
        }else{
            count=0;
        }
    }
    return maxi;
}







//optimal approach of missing number
static int missing(int arr[],int n){

    int xor1=0,xor2=0;
    for(int i=0;i<n;i++){
        xor1=xor1^i;
        xor2=xor2^arr[i];

    }
    return xor1^xor2;
}
    
}
