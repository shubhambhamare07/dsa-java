package patternspart1;

public class starpattern {
    public static void main (String args[]) {
        int line,star,n=4;
        for ( line=1; line <=n ; line++) {
            for (star=1 ; star<=line ; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
    }

}
