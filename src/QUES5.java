import java.util.Scanner;

public class QUES5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int ans=1;
        while(n>0){
            ans*=n;
            n--;
        }
        System.out.println("The factorial of number is "+ans);
    }
}
