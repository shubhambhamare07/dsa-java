package operators;
import java.util.*;
public class bonuschecker {
    public static void main (String args[]) {
        Scanner sc = new Scanner (System.in);
        int experience = 3;
        int score = 85;
        ++experience;
        int expofemployee = sc.nextInt();
        int scoreofemployee = sc.nextInt();
        System.out.println((expofemployee > 3) && (scoreofemployee >= 80));

    }
}
