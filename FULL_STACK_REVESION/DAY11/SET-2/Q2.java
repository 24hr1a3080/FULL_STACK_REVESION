import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = obj.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase letter");
        }
        else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase letter");
        }
        else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        }
        else {
            System.out.println("Special character");
        }
    }
}
