package operators;
import java.util.*;
public class relational {
    public static void main (String args[]) {

        Scanner sc = new Scanner (System.in);
        int A = sc.nextInt();
        // to check even and greater than 10
        System.out.println((A > 10) && (A % 2 == 0 ));
    }
}
