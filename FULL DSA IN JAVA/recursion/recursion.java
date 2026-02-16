public class recursion{
    // In decreasing order by using recursion //T.C. O(n) S.C. O(n)
    public static void PrintNumberInDecreasingOrde(int n,char ch){
        if(n==1){
            System.out.print("1.");
            return;
        }
        System.out.print(n);
        System.out.print(ch+" ");
        PrintNumberInDecreasingOrde(n-1,(char)(ch-1));
    }
    // In increasing order by using recursion //T.C. O(n) S.C. O(n)
    public static void printIncr(int n) {
        if(n==1){
            System.out.print("1 ");
            return;
        }
        printIncr(n-1);
        System.out.print(n+" ");
        
    }
    // factorial of n number //T.C. O(n) S.C. O(n)
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        return n*fact(n-1);
    }
    // print sum of first n natural numbers //T.C. O(n) S.C. O(n)
    public static int SumFirst(int n){
        if(n==0){
            return 0;
        }

        return n + SumFirst(n-1);
    }
    // print nth fibonacci number //T.C. O(2^n) S.C. O(n)
    public static int fib(int n){
        if(n==0){
            return 0;
        }else if(n==1){
            return 1;
        }
        return fib(n-1)+fib(n-2);
    }
    // find the given array sorted or not //T.C. O(n) S.C. O(n)
    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    // find the first occourence (first time kis index par element mila) of element in array //T.C. O(n) S.C. O(n)
    public static void isFind(int arr[],int key,int i){
        if(i==arr.length-1){
            System.out.println("Element is not present in array");
            return;
        }
        if(arr[i]==key){
            System.out.println("Element is found in index "+i);
            return;
        }
        isFind(arr, key, i+1);
    }
     // find the last occourence (last time kis index par element mila) of element in array //T.C. O(n) S.C. O(n)
    public static void isFindlast(int arr[],int key,int i){
        if(i==0){
            System.out.println("Element is not present in array");
            return;
        }
        if(arr[i]==key){
            System.out.println("Element is found in index "+i);
            return;
        }
        isFindlast(arr, key, i-1);
     }
     //find x ^ n //T.C. O(n) S.C. O(n)
     public static int ispower(int x,int n){
        if(n==0){
            return 1;
        }
        return x*ispower(x, n-1);
     }
      //find x ^ n //T.C. O(log(n)) S.C. O(n) (optimized code)
     public static int ispower2(int x,int n){
        if(n==0){
        return 1;
        }

        int helfPower = ispower2(x,n/2);
       
        if(n%2==0){
        return helfPower*helfPower;
        }else{
        return x*helfPower*helfPower;
        }
    }
    //remove duplicate character in string 
    public static void duplicate(String str,int i, StringBuilder newStr,boolean map[] ){
        //base case
        if(i==str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(i);
        if(map[currChar - 'a']==true){
            duplicate(str, i+1, newStr, map);
        }else{
            map[currChar -'a']=true;
            duplicate(str, i+1, newStr.append(currChar), map);
        }
    }
    //friend pairing problem
    public static int friPair(int n){
        if(n==1||n==2){
            return n;
        }
        return friPair(n-1)+(n-1)*friPair(n-2);
    }
    //binary String problem 
    public static void binStr(int n,int lastPlace ,String str){
        //base case
        if(n==0){
            System.out.println(str);
            return;
        }
        if(lastPlace == 0){
            // for "0"
            binStr(n-1, 0, str+"0");
            // for "1"
            binStr(n-1,1, str+"1");
        }else{
            binStr(n-1, 0, str+"0");
        }
    }
    public static void main(String[] args) {
     binStr(4,0,new String(""));
    }
}