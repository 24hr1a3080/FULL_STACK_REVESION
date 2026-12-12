import java.util.Scanner;
public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter classes attended: ");
        int attended = sc.nextInt();
        System.out.print("Enter total classes conducted: ");
        int conducted = sc.nextInt();
        double percentage = (attended * 100.0) / conducted;
        System.out.println("Attendance Percentage: " + percentage + "%");
    }
}
