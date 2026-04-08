public class MathUtils {
    static int Max(int a,int b){
        if(a>b)return a;
        return b;
    }
    static int Min(int a,int b){
        if(a>b)return b;
        return a;
    }
    static boolean IsEven(int number){
        if((number&1)==0)return true;
        return false;
    }
    static int Absolute(int number){
        if(number<0)return -number;
        return number;
    }
    //Cuz i can't skip optimization here, so i used Binary Exponentiation
    static double FastPower(int base,int exp){
        int res = 1;
        while (exp>0) {
            if ((exp & 1)==1) {
                res *= base;
                exp--;
            } else {
                base *= base;
                exp /= 2;
            }
        }
        return res;
    }
    static double Power(double base,int exp){
        double res=1;
        for (int i=0;i<exp;i++){
            res*=base;
        }
        return res;
    }
}
