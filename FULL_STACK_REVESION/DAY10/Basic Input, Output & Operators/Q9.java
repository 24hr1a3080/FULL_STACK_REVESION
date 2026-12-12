import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter annual interest rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter number of years: ");
        int years = sc.nextInt();
        double interest = (principal * rate * years) / 100;
        double balance = principal + interest;
        System.out.println("Simple Interest: Rs." + interest);
        System.out.println("Final Balance: Rs." + balance);
    }
}
