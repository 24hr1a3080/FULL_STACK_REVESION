import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();
        int n500 = amount / 500;
        amount = amount % 500;
        int n200 = amount / 200;
        amount = amount % 200;
        int n100 = amount / 100;
        amount = amount % 100;
        int n50 = amount / 50;
        amount = amount % 50;
        int n20 = amount / 20;
        amount = amount % 20;
        int n10 = amount / 10;
        amount = amount % 10;
        int n5 = amount / 5;
        amount = amount % 5;
        int n2 = amount / 2;
        amount = amount % 2;
        int n1 = amount;
        System.out.println("500 Notes: " + n500);
        System.out.println("200 Notes: " + n200);
        System.out.println("100 Notes: " + n100);
        System.out.println("50 Notes: " + n50);
        System.out.println("20 Notes: " + n20);
        System.out.println("10 Notes: " + n10);
        System.out.println("5 Notes: " + n5);
        System.out.println("2 Notes: " + n2);
        System.out.println("1 Notes: " + n1);
    }
}
