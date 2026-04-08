public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println("\n----------------------------- Task 1 -----------------------------\n");
        System.out.println("Max of (2,5)= "+MathUtils.Max(2,5));
        System.out.println("Min of (2,5)= "+MathUtils.Min(2,5));
        if(MathUtils.IsEven(5)){
            System.out.println("5 is even number");
        }
        else{System.out.println("5 not an even number");}
        System.out.println("Absolute of -20= "+MathUtils.Absolute(-20));
        System.out.println("(Using fastPower) 2 power 6= "+MathUtils.FastPower(2,6));
        System.out.println("2 power 6= "+MathUtils.Power(2,6));

        //Task 2
        System.out.println("\n----------------------------- Task 2 -----------------------------\n");
        System.out.println(StringUtils.IsEmpty("Trezeguet"));
        System.out.println(StringUtils.Capitalise("alahly bymout w thoroub bytfarag"));
        System.out.println(StringUtils.Repeat("alahly & real madrid ",3));
        System.out.println("The number of times the character 'a' appears 'in' \"alahly=\" "+StringUtils.CountChar("alahly",'a'));

        //Task3
        System.out.println("\n----------------------------- Task 3 -----------------------------\n");
        System.out.println("2+3= "+Calculator.add(2,3));
        System.out.println("2.5+7.5= "+Calculator.add(2.5,7.5));
        System.out.println("4+5+6= "+Calculator.add(4,5,6));
        System.out.println(Calculator.add("hwa da ","alahly bta3na?"));

        //Task 4 -> mal8y(Haram)
        //Task 5
        System.out.println("\n----------------------------- Task 5 -----------------------------\n");
        if (NumberUtils.IsPrime(7)){
            System.out.println("Number 7 is a Prime number");}
        else{
            System.out.println("Number 7 not a Prime number");
        }

        if (NumberUtils.IsPalindrome(45654)){
            System.out.println("Number 45654 is a Palindrome number");}
        else{
            System.out.println("Number 45654 not a Palindrome number");
        }

        System.out.println("sum of digits of 345 = "+NumberUtils.SumDigits(345));
        System.out.println("Number 389 after Reversed= "+NumberUtils.ReverseNumber(389));
    }
}