package functions;
import java.util.*;
public class avgofthreenum {
    
    public static float avgofthree(){
        Scanner sc = new Scanner (System.in);
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        float average = (a+b+c)/3;
        return average;
    }

    public static void main (String args[]) {
        float result = avgofthree();
        System.out.println(result);
        
    }

}
