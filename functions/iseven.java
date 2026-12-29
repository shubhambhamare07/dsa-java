package functions;
import java.util.*;
public class iseven {
    
    public static boolean isevenornot() {
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        if (a % 2 == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main (String args[]) {
        boolean result = isevenornot();
        System.out.println("Result is " + result);
    }
}
