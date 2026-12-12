import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter distance (KM): ");
        double distance = obj.nextDouble();
        System.out.println("Enter mileage (KM/L): ");
        double mileage = obj.nextDouble();
        System.out.println("Enter fuel price: ");
        double price = obj.nextDouble();
        double fuel = distance / mileage;
        double cost = fuel * price;
        System.out.println("Fuel Required: " + fuel + " Litres");
        System.out.println("Total Fuel Cost: Rs." + cost);
    }
}
