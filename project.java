package codingal.SecondSetOfClasses.classEleven;

import java.util.Scanner;

class banksystem {

    double createAccount(Scanner sc){
        System.out.print("Enter intial deposit: ");
        double amount = sc.nextDouble();
        return amount;
    }


    double deposit(double amount, double depositAmount){
        double newamount = depositAmount + amount;
        System.out.println("Your new updated balance is: " + amount);
        return newamount;
    }

    double withdraw(double amount, double withdrawAmount){
        double newamount = amount - withdrawAmount;
        System.out.println("Your new updated balance is: " + amount);
        return newamount;

    }

    void checkBalance(double amount){
        System.out.println("$" + amount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        banksystem obj = new banksystem();

        double amount = obj.createAccount(sc);
        double newamount = obj.deposit(amount, 100);
        double newamount2 = obj.withdraw(newamount, 150);
        obj.checkBalance(newamount2);
    }
    
    
}
