package loops;
import java.util.*;

public class factorial {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int i;
        int f=1;
        for(i=n; i>=1; i--) {
            f = f * i ;
        }
        System.out.println("Factorial is" + f );
    }
}