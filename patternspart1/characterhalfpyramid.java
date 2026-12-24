package patternspart1;

public class characterhalfpyramid {
    public static void main (String args[]) {
        int line,chars,n=4;
        char ch = 'A';
        for ( line=1; line <=n ; line++) {
            for (chars=1; chars<=line ; chars++) {
                System.out.print(ch);
                ch++;
            }
        System.out.println();    
        }
        
    }

}
