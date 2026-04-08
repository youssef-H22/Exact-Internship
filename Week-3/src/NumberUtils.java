public class NumberUtils {
    static boolean IsPrime(int n){
        if(n==2){return true;}
        if(n<2 || (n&1)==0){return false;}
        for(int i=3;i*i<=n;i+=2){
            if((n%i)==0){return false;}
        }
        return true;
    }
    static boolean IsPalindrome(int n){
        return n==ReverseNumber(n);
    }
    static int ReverseNumber(int n){
        int reversed=0;
        while (n!=0){
            reversed=reversed*10+(n%10);
            n/=10;
        }
        return reversed;
    }
    static int SumDigits(int n){
        if(n==0){return 0;}
        return (n%10)+SumDigits(n/10);
    }
}
