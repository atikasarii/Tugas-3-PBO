package Task1_Operator;

public class Penambahan2 {
 public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;
        
        System.out.println("X = " + x );
        System.out.println("W = " + w );


        y = 8 - x++;
        z = 8 - ++w; 
        
        System.out.println("\nPre-Increment: ");
        System.out.println("Y = 8 - x++\n  = " + y);

        System.out.println("\nPost-Increment: ");
        System.out.println("Z = 8 - ++w\n  = " + z );
    }
}
