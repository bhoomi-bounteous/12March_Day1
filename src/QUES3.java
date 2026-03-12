import java.util.Scanner;

public class QUES3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the character to check");
        String c=sc.next();
        switch (c){
            case "a":
            case "A":
                System.out.println("It is a vowel");
                break;
            case "e":
            case "E":
                System.out.println("It is a vowel");
                break;
            case "i":
            case "I":
                System.out.println("It is a vowel");
                break;
            case "o":
            case "O":
                System.out.println("It is a vowel");
                break;
            case "u":
            case "U":
                System.out.println("It is a vowel");
                break;
            default:
                System.out.println("It is not a vowel");
        }
    }
}
