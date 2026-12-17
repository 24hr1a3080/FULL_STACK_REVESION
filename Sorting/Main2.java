import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        Arrays.sort(arr);
        
        int max = arr[n - 1];
        int secondLargest = -1;
        
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < max) {
                secondLargest = arr[i];
                break;
            }
        }
        
        System.out.println(secondLargest);
        sc.close();
    }
}
