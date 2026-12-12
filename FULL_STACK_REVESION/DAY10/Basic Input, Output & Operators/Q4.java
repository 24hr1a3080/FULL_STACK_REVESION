import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter Days:");
        int days = obj.nextInt();
        System.out.println("Enter hours:");
        int hours = obj.nextInt();
        System.out.println("Enter minutes:");
        int minutes = obj.nextInt();
        int total1 = days * 86400;
        int total2 = hours * 3600;
        int total3 = minutes * 60;
        int total = total1 + total2 + total3;
        System.out.println("total number of seconds:" + total);
    }
    
}
