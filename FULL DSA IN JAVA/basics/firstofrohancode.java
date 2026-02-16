import java.util.*;
public class firstofrohancode {
  public static boolean is_prime(int x){
    if (x==1){
      return false;
    }
     for(int i = 2 ; i<=Math.sqrt(x) ; i++){
       if(x%i==0){
        return false;
       }
     }
     return true;
  }
  public static void rangeOfPrime(int a, int b){
     for(int i=a; i<=b;i++){
      if(is_prime(i)){
        System.out.print(i+" ");
      }
     }
  }
  public static int power( int b){
    int mul =1;
    for(int i=0;i<b;i++){
      mul *=2;
    }
    return mul;
  }
   public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    //int decimal=0,i=0;
    //int b = sc.nextInt();
    //while(a>0){
    // decimal += (a%2)*Math.pow(10,i);
    // a /=2;
    // i++;
   // }
   //int count = 1;
   for(int i=1;i<=n;i++){
    for(int j=1;j<=n-i;j++){
      System.out.print(" ");
    }
    for(int j=1;j<=(2*i-1);j++){
      System.out.print("*");
    }
    System.out.println();
    }
    for(int i=1;i<=n;i++){
      for(int j=1;j<i;j++){
        System.out.print(" ");
      }
      for(int j=(2*(n-i+1)-1);j>0;j--){
        System.out.print("*");
      }
      System.out.println();
      }
    
  }
}