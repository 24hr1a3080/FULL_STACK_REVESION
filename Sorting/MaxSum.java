package Sorting;

import java.util.Scanner;

public class MaxSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = {2, 1, 5, 1, 3, 2};

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        int max = 0;

        for (int i = 0; i <= a.length - k; i++) {
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += a[j];
            }

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println("Maximum Sum: " + max);

        sc.close();
    }
}