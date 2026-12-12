import java.util.Scanner;
class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long n = Math.abs((long) sc.nextInt());
        long product = 1;
        do {
            product *= n % 10;
            n /= 10;
        } while (n > 0);
        System.out.println("Product: " + product);
    }
}
