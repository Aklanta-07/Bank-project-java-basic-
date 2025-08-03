package HDFC;

import java.util.Scanner;

public class BankAccount {
   static String bankName;
   static String branchName;
   static String ifsc;

    long accNum;
    String accHName;
    double balance;

    Address address;

   public void deposit(double amt)throws IllegalArgumentException{
        if(amt<=0){
            throw new IllegalArgumentException("Do not pass Negative value");
        }
        balance=balance+amt;
        alert(amt," credited "," to ");

    }
   public double withdraw(double amt)throws IllegalArgumentException,IllegalStateException{
        if(amt<=0){
            throw new IllegalArgumentException("Do not pass -ve amount");

        }
        if(amt>balance){
            throw new IllegalStateException("Insufficient Balance");

        }
        balance=balance-amt;
        alert(amt," debited "," from ");

        return amt;
    }

    private void alert(double amt,String action,String gram){
        System.out.println("Amount"+amt+"is" + action +gram+ "your account"+accNum);
        System.out.println("Current balance in your account:"+balance);


    }
    public void currentBalance(){
        System.out.println(balance);
    }
    public void transferMoney(double amt,BankAccount destAcc)throws IllegalArgumentException,IllegalStateException{
       withdraw(amt);
       destAcc.deposit(amt);
       System.out.println("Amount"+amt+"is transferred to"+destAcc.accNum);

    }

    static void setBankName(){
        System.out.println("Bank Name:"+bankName);
    }
    static void setBranchName(){
        System.out.println("Branch Name:"+branchName);
    }
    static void setIfsc(){
        System.out.println("IFSC Code:"+ifsc);
    }
    void display(){
        System.out.println("Bank :"+bankName);
        System.out.println("Branch:"+branchName);
        System.out.println("IFSC:"+ifsc);
        System.out.println("Acc No:"+accNum);
        System.out.println("Acc HName:"+accHName);
        System.out.println("Balance:"+balance);
        System.out.println("Flat No:"+address.flatNo);
        System.out.println("Street No:"+address.streetNo);
        System.out.println("City:"+address.city);
    }


}
