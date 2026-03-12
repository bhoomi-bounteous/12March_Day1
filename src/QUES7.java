import java.util.Scanner;

public class QUES7 {
    static int fibonacci(int n){
        if(n==1) return 0;
        if(n==2) return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of sequence want to print");
        int n=sc.nextInt();
        for (int i=1;i<=n;i++){
            System.out.print(fibonacci(i)+" ");
        }
    }
}
