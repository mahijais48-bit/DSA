public class day6 {



    //palindrome
         static boolean checkPrime(int num) {
if(num<=1){
    return false;
}
if(num==2){
    return true;
}
if(num%2==0){
    return false;
}
for(int i=3;i*i<=num;i++){

if(i%num==0){
    return false;
}

}

return true;

    }





//reverse the array

static int[] reverse(int arr[]){

    int left=0;
    int right=arr.length-1;

    while(left<right){
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        right--;
        left++;

    }

    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]);
    }
    return arr;
}

//sorted and rotate

static boolean sortandrotate(int arr[]){
int count=0;
int n=arr.length;
for(int i=0;i<n;i++){
    if(arr[i]>arr[(i+1)%n]){
        count++;
    }
    if(count>1){
        return false;
    }
}

    return true;
}
//sum of digit until it become one digit;

static int onedigitsum(int num){
    while(num>=10){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num=num/10;
        }
        num=sum;
    }

    return num;
}


//fibonacci series

static long fibo(int n){
    long prev1=0;
    long prev2=1;
    if(n<=1){
        return n ;   }

    for(int i=0;i<n;i++){
        long current =prev1+prev2;

        prev1=prev2;
        prev2= current;

    }

    return prev2;
}
    public static void main(String[] args){
         //System.out.println(onedigitsum(564));

        System.out.println(fibo(6));

       // System.out.println(checkPrime(34));


        // int arr[]={3,4,5,2,1};
        // System.out.println(sortandrotate(arr));
        // reverse(arr);


//         int n=7;
//         boolean isPrime=true;
//         if(n<=1){
//         isPrime=false;
//         }
//         if(n==2){
// isPrime=true;        }
//         if(n%2==0){
// isPrime=false;        }
// else{
//         for(int i=3;i*i<=n;i+=2){
//             if(i%n==0){
//             isPrime=false;            
             
//         }
        
    }
}

// if(isPrime){
//     System.out.println("prime");
// }else{
//         System.out.println("not prime");

// }


