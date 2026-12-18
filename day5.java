import java.util.ArrayList;

public class day5{

     //recurssion
  static void printUp(int N) {
    if (N <= 0) return;     
    printUp(N - 1);         
    System.out.println(N);   
}


static void tail(int n){
    if(n<=0) return;
    System.out.print(n);
    tail(n-1);
}


static void parameter(int n,int remaining){
    if(remaining<=0) return;
        System.out.println(n);
        parameter(n,remaining-1);
    
}


static int sum(int n){
    if(n<=0) return 0;
    return n+ sum(n-1);
}


static long factorial(int n){
    if(n<=0)return 1;
    return n*factorial(n-1);
}

//sumofarray using recurssion
static int sumarray(int a[]){
    return sum(a,0);
}
static int sum(int a[],int index){
    if(index==a.length) return 0;
return a[index]+sum(a,index+1);
}

//reverse and palindrome

static ArrayList<Character> reverse(char []s){

    ArrayList<Character>rev=new ArrayList<>();
    for(int i=s.length-1;i>=0;i--){
        rev.add(s[i]);
    }
    return rev; 
}

static void reverse1(char ch[]){
    int left=0;
    int right=ch.length-1;
    while(left<right){
        char temp=ch[left];
        ch[left]=ch[right];
        ch[right]=temp;
        right--;
        left++;
    }
    return;
}



static boolean palindrome(String s1){
    int left=0;
    int right=s1.length()-1;
    while(left<right){
        while(left<right && !Character.isLetterOrDigit(s1.charAt(left))){
            left++;
        }
        while(left<right && !Character.isLetterOrDigit(s1.charAt(right))){
            right--;

        }
        if(Character.toLowerCase(s1.charAt(left))!=Character.toLowerCase(s1.charAt(right))){
            return false;
        }
    }



    return true;
}



    public static void main(String[] args){
        char ch[]={'h','e','l','l','o'};
        char s[]={'h','e','l','l','o','j'};
        String s1="man, a plan, a canal: Panama";

        System.out.println(palindrome(s1));

        reverse1(ch);

        System.out.println(reverse(s));

        
    //  printUp(9);
    //     tail(5);
   // parameter(3,7);
   //System.out.println(sum(6));
   //System.out.println(factorial(5));


//    int a[]={3,5,4,1};
// System.out.println(sumarray(a));
    }
}

