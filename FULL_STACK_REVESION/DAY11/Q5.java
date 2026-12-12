public class Q5 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < arr.length; i += 2) {
            sum = sum + arr[i];
        }

        System.out.println("Sum: " + sum);
    }
}
