package HDFC;

import java.util.Scanner;


public class Bank {
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);


        System.out.print("Enter Bank Name:");
        BankAccount.bankName  =scn.nextLine();
        System.out.print("Enter Branch Name:");
        BankAccount.branchName=scn.nextLine();
        System.out.print("Enter IFSC code:");
        BankAccount.ifsc      =scn.next();

        BankAccount acc1=new BankAccount();
       BankAccount acc2=new BankAccount();
        BankAccount acc3=new BankAccount();

        //acc1 instance field initialization with "HK" value-
        System.out.print("How many account's do you want to open ?: ");
        int noOfAccounts=scn.nextInt();

        BankAccount[] acc=new BankAccount[noOfAccounts];
        for(int index=0;index<noOfAccounts;index++){
            System.out.println("\n Enter customer"+ (index+1) +"details");
             acc[index]=new BankAccount();
            System.out.print("Enter Account No\t:");
            acc[index].accNum  =scn.nextLong();
            scn.nextLine();

            System.out.print("Enter Acc HName\t:");
            acc[index].accHName= scn.nextLine();

            System.out.print("Enter Balance\t:");
            acc[index].balance =scn.nextDouble();

            System.out.println("\n Enter customer"+ (index+1) +" Address details");
            acc[index].address=new Address();
            System.out.print("Enter Street No\t:");
            acc[index].address.streetNo=scn.nextInt();

            System.out.print("Enter Flat No\t:");
            acc[index].address.flatNo  =scn.next();
            scn.nextLine();

            System.out.print("Enter city\t:");
            acc[index].address.city=scn.nextLine();

        }

        System.out.println("\nAll account's details");
        for( int index=0;index<noOfAccounts;index++){
            System.out.println("Acc"+(index+1)+"details");
            acc[index].display();
            System.out.println();

        }



       acc[0].deposit(5000);
       double amt=acc[0].withdraw(2000);
       acc[0].currentBalance();
       acc[0].transferMoney(5000,acc2);


    }
}
