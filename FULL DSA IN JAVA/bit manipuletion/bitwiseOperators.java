public class bitwiseOperators {
    //find a^n in fast way 
    public static int fastExp(int a, int n){
        int ans = 1;
        while(n>0){
            if((n&1)==1){
                ans = ans *a;
            }
            a = a*a;
            n= n>>1;
        }
        return ans;
    }
    // count set bit in a number 
    // T.C. O(log n)
    public static void countSetNumber(int n){
        int count =0;
        while(n!=0){
            if((n&1)==1){
                count++;
            }
            n= n>>1;
        }
        System.out.println(count);
    }
    //check a number is a power of 2 or not
    public static void powerOf2ornot(int n){
        int bitMask = n&(n-1);
        if(bitMask == 0){
            System.out.println("yes the number "+n +" is power of 2");
        }else{
            System.out.println("no the number "+n +" is power of 2");
        }
    }
    // clean last ith bit
    public static int cleanLastIthBit(int n,int i){
        /*int newbit =0;
        for(int j=0;j<i;j++){
            newbit = clean_ith_bit(n, j);
            n=newbit;
        }
        return newbit;*/
        // more compact code
        int bitmark = (~0)<<i;
        return n&bitmark;
    }
    // clean range of bits
    public static int cleanRangeOfBits(int n,int m,int g){
        /*int newbit =0;
        for(int j=m;j<g+1;j++){
            newbit = clean_ith_bit(n, j);
            n=newbit;
        }
        return newbit;*/
        // more compact code
       int a = ((~0)<<(g+1));
        int b = (1<<m)-1;
        int bitmark = a|b;
        return n &bitmark;
    }
    //find ith bit
    public static void Get_ith_bit(int n,int i){
        int bitmark = 1<<i;
       if((n&bitmark)==0){
        System.out.println("0");
       }else{
        System.out.println("1");
       }

    }
    // set ith bit
    public static int set_ith_bit(int n,int i){
        int bitmark = 1<<i;
        return n|bitmark;
    }
    //clean ith bit
    public static int clean_ith_bit(int n,int i){
        int bitmark = 1<<i;
        return n&(~bitmark);

    }
    //update ith bit
    public static int update_ith_bit(int n,int i,int newbit){
        /*if(newbit ==0){
            return clean_ith_bit(n, i);
        }else{
            return set_ith_bit(n, i);
        }*/
        //compact form
        n = clean_ith_bit(n, i);
        return n|(newbit<<i);
    }
    //find ith bit
    public static void oddOrEven(int n){
        int bitMask = 1;
        if((n&bitMask) == 0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        //AND operator
        //System.out.println(5&6);
        //OR operator
        //System.out.println(5|6);
        //XOR operator
        //System.out.println(5^6);
        //one's complement operator
        //System.out.println(~0);
         //left shift operator
        //System.out.println(5<<2);
         //right shift operator
        //System.out.println(6>>1);
        System.out.println(fastExp(3, 5));
    }
}
