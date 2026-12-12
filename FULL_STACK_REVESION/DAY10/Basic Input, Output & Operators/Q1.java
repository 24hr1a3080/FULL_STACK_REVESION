import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int loginHour,loginMin;
        int logoutHour,logoutMin;
        System.out.println("enter login hour:");
        loginHour = obj.nextInt();
        System.out.println("enter login minutes:");
        loginMin = obj.nextInt();
        System.out.println("enter logout hour:");
        logoutHour = obj.nextInt();
        System.out.println("enter logout minutes:");
        logoutMin = obj.nextInt();
        int loginTime = loginHour*60 + loginMin;
        int logoutTime = logoutHour*60 + logoutMin;
        int totalMinutes = logoutTime - loginTime;
        int hour = totalMinutes /60;
        int  minutes = totalMinutes % 60;
        System.out.println("Total Working Hours: "
                + hour + " hours " + minutes + " minutes");

    }
    
}
