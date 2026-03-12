import java.util.Scanner;

public class QUES8 {
    static boolean isPrime(int num){
        for(int i=2;i*i<=num;i++){
            if(num%i==0){
               return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to be checked");
        int num=sc.nextInt();
        if(isPrime(num)) System.out.println("The number is prime number");
        else System.out.println("The number is not prime");
    }
}
