package Day9;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        double bill;
        double discount;
        double total;
        System.out.println("enter bill amount:");
        bill = obj.nextDouble();
        System.out.println(" enter discount amount:");
        discount = obj.nextDouble();
        total = bill - (bill*discount/100);
        System.out.println("total Bill Amount: " + total);
        obj.close();
    }
    
}
