import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = Math.abs(sc.nextInt());
        int last = num % 10;
        while (num >= 10) {
            num = num / 10;
        }
        int first = num;
        System.out.println("First Digit: " + first);
        System.out.println("Last Digit: " + last);
    }
}
