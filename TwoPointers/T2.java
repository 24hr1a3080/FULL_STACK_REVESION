package TwoPointers;
import java.util.Scanner;

public class T2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 0; i < n / 2; i++) {
            if (arr[i] == arr[n - 1 - i]) {
                count++;
            }
        }

        if (count == n / 2) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}