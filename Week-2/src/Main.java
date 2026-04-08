import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        //Task 1
        System.out.println("\n----------------------------- Task 1-----------------------------\n");
        byte scores[]={98,86,70,55,40};
        for(byte score :scores){
            if(score>=90){
                System.out.println("Excellent you got A!");
            }
            else if(score>=80){
                System.out.println("Good you got B!");
            }
            else if(score>=70){
                System.out.println("you got C!, Needs improvement");
            }
            else if(score>=50){
                System.out.println("you got D!, Needs improvement!");
            }
            else {
                System.out.println("you got F!, Markb w yala 3la Italia");
            }
        }

        //Task 2
        System.out.println("\n----------------------------- Task 2-----------------------------\n");
        for (byte day=1;day<=8;day++){
            String dayName=switch(day){
                case 1->"Saturday";
                case 2->"Sunday";
                case 3->"Monday";
                case 4->"Tuesday";
                case 5->"Wednesday";
                case 6,7->"Weekend";
                default -> "Invalid";
            };
            if(day<=7){
                System.out.println("Today is: "+dayName);
            }
            else{
                System.out.println(dayName+" day");
            }
        }

        //Task 3
        System.out.println("\n----------------------------- Task 3-----------------------------\n");
        for (int i=1;i<=5;i++){
            if(i==1){
                System.out.printf("%10d",i);
            }
            else{
                System.out.printf("%5d",i);
            }
        }
        System.out.println();
        for (int i=1;i<=12;i++){
            System.out.printf("%5d",i);
            for (int j=1;j<=5;j++){
                System.out.printf("%5d",i*j);
            }
            System.out.println();
        }

        //Task 4
        System.out.println("\n----------------------------- Task 4-----------------------------\n");
        for (int i=1;i<=50;i++){
            if(i%3==0 && i%5==0){
                System.out.println("FizzBuzz");
            }
            else if(i%3==0){
                System.out.println("Fizz");
            }
            else if(i%5==0){
                System.out.println("Buzz");
            }
            else{
                System.out.println(i);
            }
        }

        //Task 5
        System.out.println("\n----------------------------- Task 5-----------------------------\n");
        double balance =1e3;
        System.out.println("Welcome U in our ATM press:\n   1: to check balance\n   2: for deposit\n   3: for Withdraw\n   4: to Exit");
        while (true){
            System.out.print("choice: ");
            int choice =scanner.nextInt();
            switch (choice){
                case 1 -> System.out.printf("Balance: $%.2f%n",balance);
                case 2 -> {
                    System.out.print("Deposit amount: ");
                    double amount=scanner.nextDouble();
                    if(amount <=0){
                        System.out.println("Invalid amount");
                    }
                    else{
                        balance+=amount;
                        System.out.printf("new balance after deposit: $%.2f%n",balance);
                    }
                }
                case 3 ->{
                    System.out.print("Withdraw amount: ");
                    double amount=scanner.nextDouble();
                    if(amount <=0){
                        System.out.println("Invalid amount");
                    }
                    else if(amount>balance){
                        System.out.println("The transaction failed, the account is insufficient.");
                    }
                    else{
                        balance-=amount;
                        System.out.printf("new balance after withdraw: $%.2f%n",balance);
                    }
                }
                case 4 ->{
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }
}