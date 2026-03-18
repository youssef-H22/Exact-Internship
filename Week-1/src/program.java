public class program {
    public static void main(String[] args) {
    //Task 1
        System.out.println("----------------Result of Task 1----------------");
        int a=15,b=4;
        System.out.println("Sum :"+HelloCalculator.Sum(a,b));
        System.out.println("Product :"+HelloCalculator.Product(a,b));
        System.out.println("Division :"+HelloCalculator.Division(a,b));
        System.out.println("Subtraction :"+HelloCalculator.Subtraction(a,b));
        System.out.println("Modulo :"+HelloCalculator.Modulo(a,b));
        System.out.println("Divisible :"+HelloCalculator.Divisibility(a,b));
    //Task 2
        System.out.println("----------------Result of Task 2----------------");
        byte byte_num=1;
        short short_num=4;
        int int_num=100_000;
        long long_num=10000_0000_0000L;
        char c='a';
        float float_num=33.4f;
        double double_num=45.6;
        boolean boolean_num=true;
        System.out.println(
                String.format("byte: %d, short: %d, int: %d, long: %d, char: %c float: %f, double: %f, boolean: %b",
                                     byte_num,short_num,int_num,long_num,c,float_num,double_num,boolean_num)
        );
        final int MAX_SCORE=100;
        //MAX_SCORE=40; //java: cannot assign a value to final variable MAX_SCORE

    //Task 3
        System.out.println("\n----------------Result of Task 3----------------");
        double price=29.99;
        int casted_price=(int)price;
        System.out.println("price in double: "+price);
        System.out.println("price after casted: "+casted_price);
        System.out.println("int division 7/2= "+(7/2));
        System.out.println("double division (double)7/2= "+((double)7/2));
        String str="42";
        int converted_string=Integer.parseInt(str);
        System.out.println("parsed int from string: "+converted_string);

    //Task 4
        System.out.println("\n----------------Result of Task 4----------------");
        String name="Youssef Hassan";
        System.out.println("Length of the name: "+name.length());
        System.out.println("Uppercase of the name: "+name.toUpperCase());
        System.out.println("Lowercase of the name: "+name.toLowerCase());
        System.out.println("First char of the name: "+name.charAt(0));
        System.out.println("Last char of the name: "+name.charAt(name.length()-1));
        System.out.println("Reversed name: "+new StringBuilder(name).reverse());
        System.out.println("Is name contains space? "+(name.contains(" ")?"Yes":"NO"));

    //Task 5
        System.out.println("\n----------------Result of Task 5----------------");
        String accountHolder="Youssef Hassan";
        long accountNumber=3923495946L;
        double balance=16000;
        boolean isActive=true;
        System.out.println(
                String.format(
                        "Here is the account information:\n Account Holder: %s\n Account Number: %d\n Account balance: $%.2f\n Is the account active? %s\n",
                        accountHolder,accountNumber,balance,isActive?"YES":"NO"
                )
        );
    }
}