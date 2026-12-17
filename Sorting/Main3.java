import java.util.*;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        double[] arr = new double[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
        }
        
        Arrays.sort(arr);
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(" ");
            sb.append(String.format("%.2f", arr[i]));
        }
        System.out.println(sb.toString());
        
        sc.close();
    }
}