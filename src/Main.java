

import java.util.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        short pin = 1234;
        double balance = 2500.75;
        int depositSuccess=0, withdrawSuccess=0;
boolean flag=true;
        byte attemps = 1;
        System.out.println("Enter your Pin:");
        short userPin = sc.nextShort();
        do {
            if (pin == userPin) {

                double total=balance;
                System.out.println("========= ATM =========\n" +
                        "1. Check Balance\n" +
                        "2. Deposit\n" +
                        "3. Withdraw\n" +
                        "4. Show Account Status\n" +
                        "5. Exit\n" +
                        "=======================");
                byte operationNum = sc.nextByte();
                switch (operationNum) {
                    case 1:
                        System.out.println("Your balance in account is: " + balance);
                        if(balance==0){
                            System.out.println("Warning: Your account is empty.");
                        }
                        break;
                    case 2:
                        System.out.println("Please enter amount deposit(must be positive): ");
                        double deposit = sc.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            total+=deposit;
                            System.out.println("successfully operation, your balance is:"+balance);
                            ++depositSuccess;
                        } else {
                            System.out.println("Invalid amount.");
                        }
                        break;
                    case 3:
                        System.out.println("Please enter amount that want transfer: ");
                        double withdraw = sc.nextDouble();
                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            total-=withdraw;
                            withdrawSuccess++;
                            if(balance!=0){
                            System.out.println("Successfully operation ,your balance is:"+balance);
                            }
                            else{
                                System.out.println("Successfully operation ,your balance is:"+balance);
                                System.out.println("Warning: Your account is empty.");
                            }

                        } else if(withdraw==0) {
                            System.out.println("Transaction cancelled.");
                        }
                        else {
                            System.out.println("Insufficient balance.");
                        }
                        break;
                    case 4:
                        if(balance>=5000){
                            System.out.println("VIP Custmer ");
                        }
                        else if(balance>=1000 &&balance<=4999.99){
                            System.out.println("Regular Custmer ");
                        }
                        else{
                            System.out.println("Low Balance ");
                        }
                        break;
                    case 5:
                        System.out.println("Thank you for using our ATM.");
                        System.out.println();
                        System.out.println("Successful deposit :"+depositSuccess);
                        System.out.println("Successful withdraw :"+withdrawSuccess);
                        System.out.println("Total money :"+Math.abs(total));
                        flag=false;
                        break;
                    default:
                        System.out.println("Invalid option!!");
                        break;
                }
                System.out.println();
            } else {

                if(attemps>=3){
                    System.out.println("Your account has been locked.");
                    flag=false;
                    break;
                }
                attemps++;
                System.out.println("Error!!,Enter your Pin Agin:");
                userPin = sc.nextShort();
            }
        } while (flag);

    }
}

