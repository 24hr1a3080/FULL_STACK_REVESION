package TwoPointers;

import java.util.Scanner;

public class T4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] c = new int[n + m];

        int i = 0, j = 0, k = 0;

        for (; i < n && j < m; ) {
            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        for (; i < n; i++) {
            c[k++] = a[i];
        }

        for (; j < m; j++) {
            c[k++] = b[j];
        }

        for (int x = 0; x < n + m; x++) {
            System.out.print(c[x] + " ");
        }
    }
}
