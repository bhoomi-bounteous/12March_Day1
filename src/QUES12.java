import java.util.Scanner;

public class QUES12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double balance=1000;
        boolean exit=false;
        while(!exit){
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit Money");
            System.out.println("3.Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("Enter the choice number");
            int choice= sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Your account balance is"+balance);
                    break;
                case 2:
                    System.out.println("Enter the amount to be deposit");
                    double deposit=sc.nextDouble();
                    balance+=deposit;
                    System.out.println("Amount has beeb dposit");
                    break;
                case 3:
                    System.out.println("Enter the amount to withdraw");
                    double withdraw=sc.nextDouble();
                    if(withdraw>balance) System.out.println("Insufficient Balance");
                    else {
                        balance-=withdraw;
                        System.out.println("Amount has been withdraw");
                    }
                    break;
                case 4:
                    exit=true;
                    System.out.println("existed");
                    break;
            }
        }
    }
}
