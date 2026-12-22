package conditonal_statements;
import java.util.*;
public class leapyear {
    public static void main (String args[]) {
        Scanner sc = new Scanner (System.in);
        int year = sc.nextInt();
        if ((int) year / 4) {
            if (year / 100) {
                if (year / 400) {
                    System.out.println("Leap year");
                }
            }
        }
        else {
            System.out.println("not a leap year");
        }
    }
}
