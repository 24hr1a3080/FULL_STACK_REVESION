package Day9;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int days;
        int weeks;
        int years;
        int remainingDays;
        System.out.println("Enter number of days:");
        days = obj.nextInt();
        years = days /356;
        days = days % 356;
        weeks = days / 7;
        remainingDays = days % 7;
        System.out.println("years:" + years);
        System.out.println("weeKs:" + weeks);
        System.out.println("remainingDays:" + remainingDays);



    }
}
