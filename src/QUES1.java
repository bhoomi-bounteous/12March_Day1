import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class QUES1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year");
        int n=sc.nextInt();
        if(n%100==0){
            if(n%400==0) System.out.println("The year is leap year");
            else System.out.println("The year is not leap year");
        }else if(n%4==0) {
            System.out.println("The year is a leap year");
        }else {
            System.out.println("The year is not leap year");
        }
    }
}