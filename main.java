package bank.application;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        account acc = new account();
        Scanner sc = new Scanner(System.in);
        double amount;
//        acc.depositFunds(100000);
//       acc.withdrawFunds(70000);
        while(true){
            System.out.println("1.deposit");
            System.out.println("2.withdraw");
            System.out.println("3.checkbalance");
            System.out.println("4.exit");
            System.out.println("enter ur choice");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("enter amount for deposit ");
                    amount = sc.nextDouble();
                    acc.depositFunds(amount);
                    break;
                case 2:
                    System.out.println("enter amount for withdraw ");
                    amount = sc.nextDouble();
                    acc.withdrawFunds(amount);
                    break;
                case 3:
                    acc.getBalance();
                    System.out.println("current balance is "+acc.getBalance());
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println(" invalid number!!! choose 1 to 4");
            }
        }
    }
}
