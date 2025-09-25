package Task1_Operator;

public class Pengurangan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;

        y = 8 - x--;
        z = 8 - --w; 

        System.out.println("W = " + w);
        System.out.println("X = " + x);

        System.out.println("\nPre-Decrement: ");
        System.out.println("Y = 8 - x--\n  = " + y);

        System.out.println("\nPost-Decrement: ");
        System.out.println("Z = 8 - --w\n  = " + z );
    }
    }
