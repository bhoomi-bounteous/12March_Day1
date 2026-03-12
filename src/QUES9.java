import java.util.Scanner;

public class QUES9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to be checked");
        int n=sc.nextInt();
        int num=n;
        int rev=0;
        while(n>0){
            rev*=10;
            rev+=(n%10);
            n/=10;
        }
        if(rev==num) System.out.println("The number is palindrome");
        else System.out.println("The number is not palindrome");
    }
}
