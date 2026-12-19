import java.util.*;


public class userbill {
        public static void main(String args[]){
            Scanner sc = new Scanner (System.in);
            float pencil = sc.nextFloat();
            float pen = sc.nextFloat();
            float eraser = sc.nextFloat();
            float costbeforegst = (pencil+pen+eraser);
            float gst = 0.18f * (costbeforegst);
            float costaftergst = (float) (gst + (costbeforegst));
            System.out.println(costaftergst);
            int $ = 24;
        }    
}
