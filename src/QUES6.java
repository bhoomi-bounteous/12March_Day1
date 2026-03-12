import java.util.Scanner;

public class QUES6 {
    public static void main(String[] args) {
        String psswrd="pass";
        Scanner sc=new Scanner(System.in);
        String s;
        do{
            System.out.println("Enter the password");
             s=sc.nextLine();
        }while(!s.equals(psswrd));
        System.out.println("Access Granted");
    }
}
